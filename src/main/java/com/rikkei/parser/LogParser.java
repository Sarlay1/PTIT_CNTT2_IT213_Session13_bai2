package com.rikkei.parser;

import com.rikkei.dto.LogIncidentDTO;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogParser {
    private static final Pattern LOG_PATTERN = Pattern.compile(
            "\\[(.*?)\\]\\s+ERROR\\s+\\[(.*?)\\]\\s+-\\s+(.*?)!\\s+" +
            "Tracking:\\s+(RK-\\d{4}-\\d{3}),\\s+" +
            "Hub:\\s+(.*?),\\s+" +
            "(Reason|Amount):\\s+(.*?),\\s+" +
            "Customer:\\s+(.*?)\\s+\\(Phone:\\s+(\\d{10})\\)"
    );

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static LogIncidentDTO parse(String rawLog) {
        Matcher matcher = LOG_PATTERN.matcher(rawLog);

        if (!matcher.find()) {
            throw new IllegalArgumentException("Invalid log format.");
        }

        LocalDateTime timestamp =
                LocalDateTime.parse(matcher.group(1), FORMATTER);

        String service = matcher.group(2);
        String message = matcher.group(3);
        String tracking = matcher.group(4);
        String hub = matcher.group(5);
        String customer = matcher.group(8);
        String phone = matcher.group(9);

        return new LogIncidentDTO(
                timestamp,
                service,
                hub,
                tracking,
                LogIncidentDTO.maskCustomer(customer, phone),
                message
        );
    }
}
