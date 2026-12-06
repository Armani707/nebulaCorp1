import java.time.DayOfWeek;

public final class Support {
    public static boolean isWeekend (DayOfWeek dayOfWeek) {
        return dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY;
    }

    public static boolean isExit (String expression) {
        return expression.equals("exit");
    }

}
