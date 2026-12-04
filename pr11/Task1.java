package pr11;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Task1 {

    public static void main(String[] args) {
        String developer = "Васильев";

        Date assigned = new Date();
      
        Date due = new Date(System.currentTimeMillis() + 7L * 24 * 60 * 60 * 1000);

        SimpleDateFormat fmt = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");

        System.out.println("Разработчик: " + developer);
        System.out.println("Задание получено: " + fmt.format(assigned));
        System.out.println("Срок сдачи: " + fmt.format(due));
    }
}
