import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        var calendar = Calendar.getInstance();
        DateFormat formatter =  new SimpleDateFormat("dd/MM/yyyy - HH:mm:ss - Z");
        System.out.println(calendar.get(Calendar.HOUR ));
        System.out.println(formatter.format(calendar.getTime()));
    }
}
