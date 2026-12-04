import java.util.Date;
import java.text.SimpleDateFormat;

public class Task1_DateTime {
    public static void main(String[] args) {
        String developerSurname = "Иванов"; // Замените на свою фамилию
        
        // Дата и время получения задания
        Date receivedDate = new Date(); 
        
        // Имитация даты сдачи (через 2 часа = 7200000 миллисекунд)
        Date submittedDate = new Date(System.currentTimeMillis() + 7200000); 
        
        // Форматирование даты
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy, HH:mm:ss");
        
        System.out.println("Фамилия разработчика: " + developerSurname);
        System.out.println("Дата и время получения задания: " + sdf.format(receivedDate));
        System.out.println("Дата и время сдачи задания:     " + sdf.format(submittedDate));
    }
}
