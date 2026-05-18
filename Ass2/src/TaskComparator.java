import java.util.Comparator;

public class TaskComparator implements Comparator<Task> {
    public int compare(Task t1,Task t2){
        int priority = t1.priority - t2.priority;
        if(priority>0)
            return -1;
        else if(priority<0)
            return 1;
        else if(t1.raised!=t2.raised)
            return t2.raised-t1.raised;
        else if(t1.raised==1 && t2.raised==1)
            return 0;
        return t1.creationDate.compareTo(t2.creationDate);
    }
}
