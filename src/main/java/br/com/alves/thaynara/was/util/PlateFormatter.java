package br.com.alves.thaynara.was.util;

public final class PlateFormatter {

    private PlateFormatter() {}

    public static String unformat (String plate){
        return plate == null ? null : plate.replaceAll("[^0-9A-Za-z]","").toUpperCase();
    }

    public static String format(String plate) {
        String clean = unformat(plate);
        if (clean != null && clean.matches("[A-Z]{3}\\d{4}")) {
            return clean.substring(0, 3) + "-" + clean.substring(3);
        }
        return clean;
    }
}
