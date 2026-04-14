package com.marcosmoreira.appdemo.core.util;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public final class DateTimeFormatters {

    private static final DateTimeFormatter SHORT_DATE_TIME = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private DateTimeFormatters() {
    }

    public static String formatInstant(Instant instant) {
        if (instant == null) {
            return "Sin inicializacion";
        }
        return SHORT_DATE_TIME.format(instant.atZone(ZoneId.systemDefault()));
    }

    public static String formatLocalDate(LocalDate date) {
        if (date == null) {
            return "Sin fecha";
        }
        return DateTimeFormatter.ofPattern("dd/MM/yyyy").format(date);
    }
}
