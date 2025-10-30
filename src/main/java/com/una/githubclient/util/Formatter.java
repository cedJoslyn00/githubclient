package com.una.githubclient.util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class Formatter {
    public static String formatDate(String isoDate) {
        if (isoDate == null || isoDate.isBlank()) return "N/A";
        try {
            Instant instant = Instant.parse(isoDate);
            return DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                    .withZone(ZoneId.systemDefault())
                    .format(instant);
        } catch (Exception e) {
            return isoDate;
        }
    }
}