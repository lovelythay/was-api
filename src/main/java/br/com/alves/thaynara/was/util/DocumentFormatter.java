package br.com.alves.thaynara.was.util;

import java.util.Locale;

public final class DocumentFormatter {

    private DocumentFormatter() {}

    public static String unformat (String document){
        return document == null ? null : document.replaceAll("[^0-9A-Za-z]","").toUpperCase();
    }
    public static String format (String document){
        String clean = unformat(document);
        if (clean == null) return null;

        return switch (clean.length()) {
            case 11 -> clean.replaceFirst("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
            case 14 -> clean.replaceFirst("(\\w{2})(\\w{3})(\\w{3})(\\w{4})(\\w{2})","$1.$2.$3/$4-$5");
            default -> document;
        };
    }
}
