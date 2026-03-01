package com.example.megaweatherapp;

import org.junit.Test;
import static org.junit.Assert.*;

public class LettersMapperTest {

    @Test
    public void transliterate_singleLetters() {
        assertEquals("a", LettersMapper.transliterate("а"));
        assertEquals("b", LettersMapper.transliterate("б"));
        assertEquals("v", LettersMapper.transliterate("в"));
        assertEquals("g", LettersMapper.transliterate("г"));
        assertEquals("zh", LettersMapper.transliterate("ж"));
        assertEquals("ts", LettersMapper.transliterate("ц"));
        assertEquals("ch", LettersMapper.transliterate("ч"));
        assertEquals("sh", LettersMapper.transliterate("ш"));
        assertEquals("shch", LettersMapper.transliterate("щ"));
        assertEquals("yu", LettersMapper.transliterate("ю"));
        assertEquals("ya", LettersMapper.transliterate("я"));
        assertEquals("y", LettersMapper.transliterate("ы"));
        assertEquals("e", LettersMapper.transliterate("э"));
        assertEquals("", LettersMapper.transliterate("ъ"));
        assertEquals("", LettersMapper.transliterate("ь"));
    }

    @Test
    public void transliterate_wholeWords() {
        assertEquals("moskva", LettersMapper.transliterate("Москва"));
        assertEquals("sankt-peterburg", LettersMapper.transliterate("Санкт-Петербург"));
        assertEquals("nizhniy-novgorod", LettersMapper.transliterate("Нижний-Новгород"));
        assertEquals("ekaterinburg", LettersMapper.transliterate("Екатеринбург"));
    }

    @Test
    public void transliterate_handlesNull() {
        assertNull(LettersMapper.transliterate(null));
        assertEquals("", LettersMapper.transliterate(""));
    }

    @Test
    public void transliterate_keepsLatinAndDigits() {
        assertEquals("Moscow 123", LettersMapper.transliterate("Moscow 123"));
    }
}