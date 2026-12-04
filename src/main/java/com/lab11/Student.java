import java.util.Date;
import java.text.SimpleDateFormat;

public class Student {
    private String name;
    private String group;
    private Date birthDate;

    public Student(String name, String group, Date birthDate) {
        this.name = name;
        this.group = group;
        this.birthDate = birthDate;
    }

    // Метод, возвращающий строковое представление даты по заданному формату
    public String getFormattedBirthDate(String formatPattern) {
        if (birthDate == null) return "Дата не указана";
        SimpleDateFormat sdf = new SimpleDateFormat(formatPattern);
        return sdf.format(birthDate);
    }

    @Override
    public String toString() {
        String shortDate = getFormattedBirthDate("dd.MM.yy");
        String mediumDate = getFormattedBirthDate("dd MMM yyyy");
        String fullDate = getFormattedBirthDate("EEEE, d MMMM yyyy 'года'");

        return "Студент: " + name + ", Группа: " + group + 
               "\nДата рождения (короткий): " + shortDate +
               "\nДата рождения (средний):  " + mediumDate +
               "\nДата рождения (полный):   " + fullDate;
    }
}
