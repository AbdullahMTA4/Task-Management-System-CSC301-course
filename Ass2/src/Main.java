import java.util.*;

public class Main {


    public static void main(String[] args) {

        PriorityQueue<Task> executedTasksQueue = new PriorityQueue<>(new TaskComparator());
        PriorityQueue<Task> pendingTasksQueue = new PriorityQueue<>(new TaskComparator());
        Stack<Task> cancelledTasks = new Stack<>();
        ArrayList<SlaveRobot> robots = new ArrayList<>();



        // write your code here
        int choice;
        do{
            System.out.println("----------------------------------------");
            System.out.println("Task Management System {CSC301, Fall2022}");
            System.out.println("----------------------------------------");
            System.out.println("1- Create a Robot");
            System.out.println("2- Create a Task");
            System.out.println("3- Run Tasks");
            System.out.println("4- Raise Priority of all tasks assigned to a specific slave robot");
            System.out.println("5- Lower Priority of any task created before a given date");
            System.out.println("6- Display Tasks");
            System.out.println("7- Cancel a Task");
            System.out.println("8- Uncancel a Task");
            System.out.println("0- Quit");
            System.out.println("----------------------------------------");
            choice = getChoice(8);

            switch (choice){
                case 1:
                    Scanner input = new Scanner(System.in);
                    System.out.print("Enter Robot ID: ");
                    int id = input.nextInt();
                    robots.add(new SlaveRobot(id));
                    break;

                case 2:
                    Scanner taskInput = new Scanner(System.in);
                    System.out.println("----------------------------------------");
                    System.out.println("Robots");
                    for(int i = 0; i<robots.size(); i++){
                        System.out.println(i+1 + "- Robot " + robots.get(i).ID );
                    }
                    System.out.println("----------------------------------------");
                    int robotChoice = getChoice(robots.size());

                    System.out.print("Would you like to assign priority?(y/n) ");
                    String assignPriority = taskInput.next();

                    int priority = 0;

                    if (assignPriority.compareTo("y") == 0){
                        System.out.print("Enter Priority(1-10): ");
                         priority = taskInput.nextInt();
                    }

                    System.out.print("Enter Expression to run: ");
                    String expression = taskInput.next();
                    Task t = new Task(priority,expression,robots.get(robotChoice-1).ID);
                    pendingTasksQueue.add(t);

                    break;

                case 3:
                    if(pendingTasksQueue.size()==0){
                        System.out.println("There are no tasks to execute");
                    }
                    else {


                        System.out.println("Tasks in Queue: " + pendingTasksQueue.size());
                        Scanner runInput = new Scanner(System.in);
                        int num;
                        System.out.print("How many tasks do you wish to execute? ");
                        do {
                            num = runInput.nextInt();
                        }
                        while (num < 0 || num > pendingTasksQueue.size());
                        for (int i = 0; i < num; i++) {
                            Task t1 = pendingTasksQueue.poll();
                            executedTasksQueue.add(t1);
                            for (SlaveRobot robot : robots) {
                                if (robot.ID == t1.runner) {
                                    robot.executeTask(t1);
                                    break;
                                }
                            }
                        }
                    }
                break;

                case 4:
                    Scanner raiseInput = new Scanner(System.in);
                    System.out.println("----------------------------------------");
                    System.out.println("Robots");
                    for(int i = 0; i<robots.size(); i++){
                        System.out.println(i+1 + "- Robot " + robots.get(i).ID );
                    }
                    System.out.println("----------------------------------------");
                    robotChoice = getChoice(robots.size());


                    ArrayList<Task> dummy = new ArrayList<>(pendingTasksQueue);

                    Iterator<Task> dummyIterator = dummy.iterator();

                    while(dummyIterator.hasNext()){
                        Task raisedTask = dummyIterator.next();
                        if(raisedTask.runner == robots.get(robotChoice-1).ID){
                            raisedTask.priority = 10;
                            raisedTask.raised = 1;
                            pendingTasksQueue.remove(raisedTask);
                            pendingTasksQueue.add(raisedTask);
                        }
                    }
                break;

                case 5:
                    int count = 0;
                    System.out.println("----------------------------------------");
                    System.out.println("Pending tasks");
                    Iterator<Task> pendingTasksIterator = pendingTasksQueue.iterator();
                    while (pendingTasksIterator.hasNext()) {
                        Task t4 = pendingTasksIterator.next();
                        System.out.println(count + "- Task " + t4.expression + " Creation Date: " + t4.creationDate);
                        count++;
                    }

                    Scanner dateInput = new Scanner(System.in);
                    System.out.print("Hours: ");
                    int hours = dateInput.nextInt();
                    System.out.print("Minutes: ");
                    int minutes = dateInput.nextInt();
                    System.out.print("Seconds: ");
                    int seconds = dateInput.nextInt();

                    Date date = new Date();
                    date.setHours(hours);
                    date.setMinutes(minutes);
                    date.setSeconds(seconds);

                    ArrayList<Task> pendingTasksQueueCopy = new ArrayList<>(pendingTasksQueue);

                    Iterator<Task> lowerTasksIterator = pendingTasksQueueCopy.iterator();

                    while (lowerTasksIterator.hasNext()) {
                        Task t4 = lowerTasksIterator.next();
                        if(t4.creationDate.getTime() - date.getTime()<0){
                            t4.priority = 0;
                            t4.raised = 0;
                            pendingTasksQueue.remove(t4);
                            pendingTasksQueue.add(t4);
                        }
                    }



                    break;



                case 6:
                    PriorityQueue<Task> displayQueueCopy = new PriorityQueue<>(executedTasksQueue);
                    int queueSize = displayQueueCopy.size();
                    System.out.println("");
                    System.out.println("********************************** Executed Tasks *************************************");
                    System.out.println("+-----------------+----------+------------+------------+-----------------------------+");
                    System.out.println("|                 |          |            |            |                             |");
                    System.out.println("| Executing Robot" + " | " + "Priority" + " |   " + "Task" + "     |    " + "Output" + "  |        " + "Date Created         |");
                    System.out.println("|                 |          |            |            |                             |");
                    System.out.println("+-----------------+----------+------------+------------+-----------------------------+");

                    for(int i = 0; i<queueSize; i++){
                        Task t3 = displayQueueCopy.poll();
                        System.out.println("| " + t3.runner + "               " + t3.priority + "            " + t3.expression + "         " + t3.output + "          " + t3.creationDate + "|");
                        System.out.println("+-----------------+----------+------------+------------+-----------------------------+");

                    }

                    PriorityQueue<Task> pendingQueueCopy = new PriorityQueue<>(pendingTasksQueue);
                    int pendingQueueSize = pendingQueueCopy.size();
                    System.out.println("");
                    System.out.println("********************************** Pending Tasks *************************************");
                    System.out.println("+-----------------+----------+------------+-----------------------------+");
                    System.out.println("|                 |          |            |                             |");
                    System.out.println("| Executing Robot" + " | " + "Priority" + " |   " + "Task" + "     |    "  + "Date Created             |");
                    System.out.println("|                 |          |            |                             |");
                    System.out.println("+-----------------+----------+------------+-----------------------------+");

                    for(int i = 0; i<pendingQueueSize; i++){
                        Task t3 = pendingQueueCopy.poll();
                        System.out.println("| " + t3.runner + "               " + t3.priority + "            " + t3.expression  + "        " + t3.creationDate + "|");
                        System.out.println("+-----------------+----------+------------+-----------------------------+");

                    }

                    break;

                case 7:

                    ArrayList<Task> pendingTasksList = new ArrayList<>();
                    count = 1;
                    while(true) {
                        if(pendingTasksQueue.size() == 0){
                            System.out.println("No pending tasks");
                            break;
                        }
                        pendingTasksList.clear();
                        count = 1;
                        System.out.println("----------------------------------------");
                        System.out.println("Pending tasks");
                        pendingTasksIterator = pendingTasksQueue.iterator();
                        while (pendingTasksIterator.hasNext()) {
                            Task t4 = pendingTasksIterator.next();
                            System.out.println(count + "- Task " + t4.expression);
                            count++;
                            pendingTasksList.add(t4);
                        }
                        System.out.println("0- Return to Menu");
                        System.out.println("----------------------------------------");
                        int cancelChoice = getChoice(pendingTasksQueue.size());
                        if(cancelChoice ==0){
                            break;
                        }
                        cancelledTasks.push(pendingTasksList.get(cancelChoice - 1));
                        pendingTasksQueue.remove(pendingTasksList.get(cancelChoice - 1));
                    }
                break;

                case 8:
                    while(true) {
                        if(cancelledTasks.size() == 0){
                            System.out.println("No cancelled tasks");
                            break;
                        }
                        System.out.println("----------------------------------------");
                        System.out.println("1- Uncancel Task " + cancelledTasks.peek().expression);
                        System.out.println("0- Return to Menu");
                        int uncancelChoice = getChoice(1);
                        if(uncancelChoice==0){
                            break;
                        }
                        Task uncancelledTask = cancelledTasks.pop();
                        pendingTasksQueue.add(uncancelledTask);
                    }
                    break;

            }
        }
        while(choice!=0);
    }

    public static int getChoice(int n){
        int choice;
        Scanner input = new Scanner(System.in);
        do{
            System.out.print("Your choice? ");
            choice = input.nextInt();
        }
        while(choice<0 || choice>n);
        return choice;
    }
}
