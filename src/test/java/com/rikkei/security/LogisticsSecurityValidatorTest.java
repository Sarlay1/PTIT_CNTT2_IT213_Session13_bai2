package com.rikkei.security;

import com.rikkei.dto.LogIncidentDTO;
import com.rikkei.parser.LogParser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LogisticsSecurityValidatorTest {

    @Test
    void shouldAppendLimit100() {
        String sql = "SELECT * FROM deliveries WHERE hub_code = 'HN-01'";
        String result = LogisticsSecurityValidator.validateSql(sql);

        assertEquals(
                "SELECT * FROM deliveries WHERE hub_code = 'HN-01' LIMIT 100",
                result
        );
    }

    @Test
    void shouldRejectDangerousSql() {
        String sql = "SELECT * FROM deliveries; DROP TABLE deliveries;";

        assertThrows(
                SecurityException.class,
                () -> LogisticsSecurityValidator.validateSql(sql)
        );
    }

    @Test
    void shouldRejectPathTraversal() {
        assertThrows(
                SecurityException.class,
                () -> LogisticsSecurityValidator.sanitizeReportPath(
                        "reports",
                        "../../Windows/System32/config.sys"
                )
        );
    }

    @Test
    void shouldMaskCustomerInformation() {
        String log = "[2026-08-21 08:30:15] ERROR [sorting-hub-hn] - Delivery delayed! " +
                "Tracking: RK-2026-001, Hub: HN-01, Reason: Vehicle breakdown, " +
                "Customer: Nguyen Van An (Phone: 0912345678)";

        LogIncidentDTO dto = LogParser.parse(log);

        assertEquals("N*** A*** (091****678)", dto.maskedCustomer());
        assertEquals("RK-2026-001", dto.trackingCode());
    }
}
