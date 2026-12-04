package pr11;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat fmt = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        fmt.setLenient(false);

        System.out.print("Введите дату и время (формат дд.мм.гггг чч:мм): ");
        String input = scanner.nextLine();

        try {
            Date userDate = fmt.parse(input);
            Date now = new Date();

            System.out.println("Введено: " + fmt.format(userDate));
            System.out.println("Сейчас:   " + fmt.format(now));

            if (userDate.before(now)) {
                System.out.println("Введённая дата раньше текущей.");
            } else if (userDate.after(now)) {
                System.out.println("Введённая дата позже текущей.");
            } else {
                System.out.println("Даты совпадают.");
            }

            System.out.println("compareTo: " + userDate.compareTo(now));

        } catch (ParseException e) {
            System.out.println("Неверный формат даты. Используйте дд.мм.гггг чч:мм");
        }
    }
}
