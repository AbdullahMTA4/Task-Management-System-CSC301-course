import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.StringTokenizer;
public class SlaveRobot {

    int ID;

    SlaveRobot(int ID){
        this.ID = ID;
        System.out.println("Robot " + this.ID + " created");
    }

    public void addTask(Task t){
        t.runner = this.ID;
    }

    public void executeTask(Task t){
        String expression = t.expression;
        expression = expression.replaceAll("-", " - "); // making sure that all items
        expression = expression.replaceAll("\\*", " * "); // are separated by a space
        expression = expression.replaceAll("/", " / ");
        expression =  expression.replaceAll("\\+", " + ");
        StringTokenizer st = new StringTokenizer(expression, " "); // using space as the token
        int total = Integer.parseInt(st.nextToken()); // first value
        while(st.hasMoreTokens()) {
            String operator = st.nextToken(); // returns the next operator
            int operand = Integer.parseInt(st.nextToken()); // returns the next operand or value
            if(operator.compareTo("+") == 0) total += operand;
            else if (operator.compareTo("-") == 0) total -= operand;
            else if (operator.compareTo("*") == 0) total *= operand;
            else if (operator.compareTo("/") == 0) total /= operand;
        }

        System.out.println("Executed Task " + t.expression);
        t.status = "Executed";
        t.output = total;



    }


}
