import java.time.DayOfWeek;
import java.time.LocalDate;

public interface Operationable {
    int sum(int a, int b);
    int divide(int a, int b);
    int multiply(int a, int b);
    int subtract(int a, int b);

    //мы хотим вернуть не выходной день
    default LocalDate calculationDate (LocalDate date) {
        final DayOfWeek dayOfWeek = date.getDayOfWeek();
        /*if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
            return date;
        }*/
        if (Support.isWeekend(dayOfWeek)) {
            return date;
        }
        return LocalDate.now();
    }
}
