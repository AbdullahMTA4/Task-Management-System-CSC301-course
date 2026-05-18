import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.PriorityQueue;

public class cOM{
    public static void main(String[] args) {
        PriorityQueue<Integer> boo = new PriorityQueue<>(new NewComparator());
        Date date = new Date();
        date.setHours(20);
        date.setMinutes(30);
        date.setSeconds(55);
        System.out.println(date);
        System.out.println( new Date().getTime()- date.getTime() );


    }

}
