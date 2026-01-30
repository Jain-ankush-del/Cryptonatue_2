package framework.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

import static framework.Logger.crit;

public class DateHelper {

    public static String getDateTimeInSpecifiedFormat(LocalDateTime date, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format, Locale.US);
        return date.format(formatter);
    }

    public static Date parseDateTime(String dateTimeToParse, String format) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format, Locale.US);
        try {
            return simpleDateFormat.parse(dateTimeToParse);
        } catch (ParseException e) {
            crit(dateTimeToParse + " - wasn't parsed");
        }
        return null;
    }
}
