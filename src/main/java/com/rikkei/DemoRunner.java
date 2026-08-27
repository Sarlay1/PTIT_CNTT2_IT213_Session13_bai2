package com.rikkei;

import com.rikkei.dto.LogIncidentDTO;
import com.rikkei.parser.LogParser;
import com.rikkei.security.LogisticsSecurityValidator;

public class DemoRunner {
    public static void main(String[] args) {
        System.out.println("===== TEST CASE 1 =====");
        try {
            String sql = "SELECT * FROM deliveries WHERE hub_code = 'HN-01'";
            System.out.println(LogisticsSecurityValidator.validateSql(sql));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n===== TEST CASE 2 =====");
        try {
            String sql = "SELECT * FROM deliveries; DROP TABLE deliveries;";
            System.out.println(LogisticsSecurityValidator.validateSql(sql));
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        System.out.println("\n===== TEST CASE 3 =====");
        try {
            System.out.println(LogisticsSecurityValidator.sanitizeReportPath(
                    "reports", "../../Windows/System32/config.sys"));
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        System.out.println("\n===== TEST CASE 4 =====");
        String log = "[2026-08-21 08:30:15] ERROR [sorting-hub-hn] - Delivery delayed! " +
                "Tracking: RK-2026-001, Hub: HN-01, Reason: Vehicle breakdown, " +
                "Customer: Nguyen Van An (Phone: 0912345678)";

        LogIncidentDTO dto = LogParser.parse(log);
        System.out.println(dto);
    }
}
