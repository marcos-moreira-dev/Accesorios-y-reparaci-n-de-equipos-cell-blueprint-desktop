package com.marcosmoreira.appdemo.core.query;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Collection;

public final class FilterSupport {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private FilterSupport() {
    }

    public static boolean matchesText(String text, String... fields) {
        if (text == null || text.isBlank()) {
            return true;
        }

        String normalized = text.trim().toLowerCase();
        for (String field : fields) {
            if (field != null && field.toLowerCase().contains(normalized)) {
                return true;
            }
        }
        return false;
    }

    public static boolean matchesExact(String value, String filter) {
        if (filter == null || filter.isBlank()) {
            return true;
        }

        String normalized = filter.trim();
        if (normalized.equalsIgnoreCase("todos")
                || normalized.equalsIgnoreCase("todas")
                || normalized.equalsIgnoreCase("todo")
                || normalized.equalsIgnoreCase("all")) {
            return true;
        }
        return normalized.equals(value);
    }

    public static boolean anyMatch(Collection<String> values, String filter) {
        if (filter == null || filter.isBlank()) {
            return true;
        }
        if (values == null || values.isEmpty()) {
            return false;
        }

        String normalized = filter.trim().toLowerCase();
        for (String value : values) {
            if (value != null && value.toLowerCase().contains(normalized)) {
                return true;
            }
        }
        return false;
    }

    public static boolean inRange(String date, String from, String to) {
        if (date == null || date.isBlank()) {
            return true;
        }

        LocalDate target = parseDate(date);
        if (target == null) {
            return true;
        }

        if (from != null && !from.isBlank()) {
            LocalDate fromDate = parseDate(from);
            if (fromDate != null && target.isBefore(fromDate)) {
                return false;
            }
        }

        if (to != null && !to.isBlank()) {
            LocalDate toDate = parseDate(to);
            if (toDate != null && target.isAfter(toDate)) {
                return false;
            }
        }

        return true;
    }

    private static LocalDate parseDate(String value) {
        try {
            return LocalDate.parse(value.trim(), DATE_FORMAT);
        } catch (DateTimeParseException ignored) {
            return null;
        }
    }
}
