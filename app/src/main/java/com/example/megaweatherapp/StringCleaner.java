package com.example.megaweatherapp;

import org.jetbrains.annotations.NotNull;

public class StringCleaner {
    @NotNull
    public static String clean(String input) {
        if (input == null) return "";
        String filtered = keepLettersNumbersSpacesAndHyphens(input);
        return filtered.replaceAll("\\s+", " ");
    }

    @NotNull
    private static String keepLettersNumbersSpacesAndHyphens(String input) {
        if (input == null) return "";
        return input.replaceAll("[^\\p{L}\\p{N}\\s-]", "").trim();
    }
}
