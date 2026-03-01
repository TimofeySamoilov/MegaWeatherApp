package com.example.megaweatherapp;

import org.junit.Test;
import static org.junit.Assert.*;

public class StringCleanerTest {

    @Test
    public void clean_removesExtraSpaces() {
        assertEquals("Москва", StringCleaner.clean("  Москва  "));
        assertEquals("Санкт Петербург", StringCleaner.clean("Санкт   Петербург"));
    }

    @Test
    public void clean_removesInvalidCharacters() {
        assertEquals("Москва", StringCleaner.clean("Москва!!!"));
        assertEquals("Санкт Петербург", StringCleaner.clean("Санкт Петербург,."));
    }

    @Test
    public void clean_handlesNull() {
        assertEquals("", StringCleaner.clean(null));
    }

    @Test
    public void clean_keepsLettersDigitsHyphens() {
        assertEquals("Ростов-на-Дону", StringCleaner.clean("Ростов-на-Дону"));
        assertEquals("Москва 123", StringCleaner.clean("Москва 123"));
    }
}