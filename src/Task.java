import java.util.ArrayList;
import java.util.Scanner;

public class Task {
    private String title;
    private String description;
    private int priority;
    static Scanner input = new Scanner(System.in);
    static ArrayList<Task> taskList = new ArrayList<Task>();
    public Task(String title, String description, int priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
    }
    public String getTitle() {

        return title;
    }
    public void setTitle(String title) {

        this.title = title;
    }
    public String getDescription() {

        return description;
    }
    public void setDescription(String description) {

        this.description = description;
    }
    public int getPriority() {
        return priority;
    }
    public void setPriority(int priority) {

        this.priority = priority;
    }
    @Override
    public String toString() {
        return "Task{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", priority=" + priority +
                '}';
    }
    public static void getUserAction() {
        System.out.println("""
                (1) Add a task
                (2) Remove a task
                (3) Update a task
                (4) List all tasks
                (5) List based on priority
                (0) Exit""");
        int choice = input.nextInt();
        input.nextLine();
        while (choice != 0) {
            try {
                switch (choice) {
                    case 1:
                        addTask();
                        break;

                    case 2:

                        removeTask();
                        break;

                    case 3:
                        updateTask();
                        break;

                    case 4:
                        System.out.println(taskList);
                        break;

                    case 5:
                        priorityList();
                        break;
                    default:
                        System.out.println("Invalid choice. Please select a valid option.");
                }
            }
            catch (Exception e) {

                System.out.println(e);
            }
            System.out.println("""
                    (1) Add a task
                    (2) Remove a task
                    (3) Update a task
                    (4) List all tasks
                    (5) List based on priority
                    (0) Exit""");
            choice = input.nextInt();
            input.nextLine();
        }
    }
    public static Task addTask(){

        System.out.println("Enter a title ");
        String title = input.nextLine();
        System.out.println("Enter a description");
        String description = input.nextLine();
        System.out.println("Enter a priority");
        int priority = input.nextInt();
        input.nextLine();
        Task newTask = new Task(title, description, priority);
        taskList.add(newTask);
        return newTask;

    }
    public static void removeTask(){
        System.out.println("Which task would you like to remove (number)");
        int indexInput = input.nextInt();
        input.nextLine();
        taskList.remove(indexInput);

    }
    public static void updateTask(){
        System.out.println("Which task would you like to update (number)");
        int updateIndex = input.nextInt();
        input.nextLine();
        Task a = addTask();
        input.nextLine();
        taskList.set(updateIndex,a);
    }
    public static void priorityList(){
        System.out.println("What priority should do you want to list 0-5");
        int priorityNum = input.nextInt();
        input.nextLine();
        int taskListSize = taskList.size();
        //noinspection ForLoopReplaceableByForEach
        for (int i = 0; i < taskListSize; i++) {
            if (taskList.get(i).getPriority() == priorityNum) {
                System.out.println(taskList.get(i));
            }
        }
    }
}


