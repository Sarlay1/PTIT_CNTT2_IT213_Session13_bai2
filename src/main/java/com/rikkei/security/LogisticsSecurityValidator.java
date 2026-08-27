package com.rikkei.security;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogisticsSecurityValidator {

    private static final Set<String> DANGEROUS_KEYWORDS = Set.of(
            "DROP", "DELETE", "UPDATE", "INSERT", "ALTER", "TRUNCATE"
    );

    public static String validateSql(String rawSql) {
        if (rawSql == null || rawSql.isBlank()) {
            throw new SecurityException("SQL cannot be empty.");
        }

        String sql = rawSql.trim();
        String upper = sql.toUpperCase();

        if (!upper.startsWith("SELECT")) {
            throw new SecurityException("Only SELECT statements are allowed.");
        }

        if (upper.contains("--") || upper.contains(";")) {
            throw new SecurityException("SQL contains dangerous characters.");
        }

        for (String keyword : DANGEROUS_KEYWORDS) {
            if (upper.matches(".*\\b" + keyword + "\\b.*")) {
                throw new SecurityException("Dangerous SQL keyword detected: " + keyword);
            }
        }

        Pattern limitPattern = Pattern.compile("(?i)LIMIT\\s+(\\d+)");
        Matcher matcher = limitPattern.matcher(sql);

        if (matcher.find()) {
            int limit = Integer.parseInt(matcher.group(1));
            if (limit > 100) {
                sql = matcher.replaceFirst("LIMIT 100");
            }
        } else {
            sql += " LIMIT 100";
        }

        return sql;
    }

    public static Path sanitizeReportPath(String baseDir, String userFileName) {
        Path basePath = Paths.get(baseDir)
                .toAbsolutePath()
                .normalize();

        Path resolvedPath = basePath.resolve(userFileName)
                .normalize();

        if (!resolvedPath.startsWith(basePath)) {
            throw new SecurityException("Path traversal detected.");
        }

        return resolvedPath;
    }
}
