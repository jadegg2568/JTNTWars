package ru.jadegg2568.jtntwars.abstractions.util;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Util {

    /**
     * Возвращает текущую дату в формате M/d/yyyy (например: 9/30/2025)
     */
    public static String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("M/d/yyyy");
        return sdf.format(new Date());
    }

    /**
     * Переводит секунды в формат MM:SS (например: 05:00)
     *
     * @param time время в секундах
     * @return строка формата MM:SS
     */
    public static String toMMSS(int time) {
        int minutes = time / 60;
        int seconds = time % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}