import java.util.Date;

public class Task {

    String expression;
    int priority;
    int runner;
    Date creationDate;
    String status;
    int raised;
    int output;
    Task(int priority, String expression, int runner){
        this.priority = priority;
        this.expression =expression;
       // this.status = status;
        this.runner = runner;
        this.creationDate = new Date();
        this.status = "Pending";
        this.raised = 0;
        System.out.println("Task created");
    }



}
