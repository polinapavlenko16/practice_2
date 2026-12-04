package pr11;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        System.out.print("Год: ");
        int year = scanner.nextInt();
        System.out.print("Месяц (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Число: ");
        int day = scanner.nextInt();
        System.out.print("Часы: ");
        int hour = scanner.nextInt();
        System.out.print("Минуты: ");
        int minute = scanner.nextInt();

        Calendar cal = new GregorianCalendar(year, month - 1, day, hour, minute);
        
        Date dateFromCal = cal.getTime();

        Date dateDirect = new Date(cal.getTimeInMillis());

        Date dateParsed = null;
        try {
            dateParsed = fmt.parse(String.format("%04d-%02d-%02d %02d:%02d", year, month, day, hour, minute));
        } catch (ParseException e) {
        }

        System.out.println("Calendar:      " + fmt.format(cal.getTime()));
        System.out.println("Date из Calendar: " + fmt.format(dateFromCal));
        System.out.println("Date напрямую:    " + fmt.format(dateDirect));
        if (dateParsed != null) {
            System.out.println("Date из строки:   " + fmt.format(dateParsed));
        }
    }
}
