package com.example.megaweatherapp;

import org.junit.Test;
import static org.junit.Assert.*;

public class URLBuilderTest {

    @Test
    public void buildUrl_forRegularCity_usesTransliteration() {
        String url = URLBuilder.buildUrl("Москва", "today");
        assertEquals("https://yandex.ru/pogoda/ru/moskva", url);
    }

    @Test
    public void buildUrl_withPeriodTomorrow_addsDay2() {
        String url = URLBuilder.buildUrl("Москва", "tomorrow");
        assertEquals("https://yandex.ru/pogoda/ru/moskva?day=2", url);
    }

    @Test
    public void buildUrl_withPeriodWeek_addsDay7() {
        String url = URLBuilder.buildUrl("Москва", "week");
        assertEquals("https://yandex.ru/pogoda/ru/moskva?day=7", url);
    }

    @Test
    public void buildUrl_handlesCityWithSpaces() {
        String url = URLBuilder.buildUrl("Санкт Петербург", "today");
        assertEquals("https://yandex.ru/pogoda/ru/sankt-peterburg", url);
    }

    @Test
    public void buildUrl_handlesCityWithHyphen() {
        String url = URLBuilder.buildUrl("Ростов-на-Дону", "today");
        assertEquals("https://yandex.ru/pogoda/ru/rostov-na-donu", url);
    }
}