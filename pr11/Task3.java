package pr11;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class Task3 {

    public static class Student {
        private String name;
        private Date birthDate;
        public Student(String name, Date birthDate) {
            this.name = name;
            this.birthDate = birthDate;
        }

        public String formatBirthDate(String format) {
            DateFormat df;
            switch (format) {
                case "medium":
                    df = DateFormat.getDateInstance(DateFormat.MEDIUM);
                    break;
                case "full":
                    df = DateFormat.getDateInstance(DateFormat.FULL);
                    break;
                default:
                    df = DateFormat.getDateInstance(DateFormat.SHORT);
            }
            return df.format(birthDate);
        }

        @Override
        public String toString() {
            return "Студент: " + name
                    + ", дата рождения: " + formatBirthDate("short");
        }

        public String getName() { return name; }
        public Date getBirthDate() { return birthDate; }
    }

    public static void main(String[] args) {
        Calendar cal = new GregorianCalendar(2004, Calendar.JUNE, 15);
        Student s = new Student("Полина Павленко", cal.getTime());

        System.out.println(s);                       // toString(), короткий формат
        System.out.println("Средний: " + s.formatBirthDate("medium"));
        System.out.println("Полный: " + s.formatBirthDate("full"));
    }
}
