import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Scanner;

public class Task2_DateComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        
        System.out.print("Введите дату в формате дд.ММ.гггг (например, 04.12.2026): ");
        String userInput = scanner.nextLine();
        
        try {
            // Парсим строку в объект Date
            Date userDate = sdf.parse(userInput);
            Date currentDate = new Date();
            
            // Сравнение через методы after() и before()
            if (currentDate.after(userDate)) {
                System.out.println("Введенная дата была в прошлом (раньше текущего времени).");
            } else if (currentDate.before(userDate)) {
                System.out.println("Введенная дата будет в будущем (позже текущего времени).");
            } else {
                System.out.println("Введенная дата совпадает с текущим системным временем.");
            }
            
            // Сравнение через метод compareTo()
            int comparison = currentDate.compareTo(userDate);
            System.out.println("Результат метода compareTo(): " + comparison + 
                               " (1 - текущая больше, -1 - текущая меньше, 0 - равны)");
                               
        } catch (ParseException e) {
            System.out.println("Ошибка! Вы ввели дату в неверном формате.");
        }
        scanner.close();
    }
}
