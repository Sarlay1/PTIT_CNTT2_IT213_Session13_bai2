package com.rikkei.dto;

import java.time.LocalDateTime;
import java.util.regex.Pattern;

public record LogIncidentDTO(
        LocalDateTime timestamp,
        String serviceName,
        String hubCode,
        String trackingCode,
        String maskedCustomer,
        String errorMessage
) {
    private static final Pattern TRACKING_PATTERN =
            Pattern.compile("^RK-\\d{4}-\\d{3}$");

    public LogIncidentDTO {
        if (!TRACKING_PATTERN.matcher(trackingCode).matches()) {
            throw new IllegalArgumentException(
                    "Invalid tracking code: " + trackingCode
            );
        }
    }

    public static String maskCustomer(String fullName, String phone) {
        return maskName(fullName) + " (" + maskPhone(phone) + ")";
    }

    private static String maskName(String fullName) {
        String[] parts = fullName.trim().split("\\s+");

        if (parts.length == 1) {
            return parts[0].charAt(0) + "***";
        }

        String first = parts[0];
        String last = parts[parts.length - 1];

        return first.charAt(0) + "*** " + last.charAt(0) + "***";
    }

    private static String maskPhone(String phone) {
        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException("Invalid phone number.");
        }

        return phone.substring(0, 3) + "****" + phone.substring(7);
    }
}
