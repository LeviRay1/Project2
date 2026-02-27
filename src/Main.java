// Levi Ray
// CSCI 1660
// Project 2
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Task> taskList = new ArrayList<Task>();
    public static void main(String[] args) {

        System.out.println("""
                    (1) Add a task
                    (2) Remove a task
                    (3) Update a task
                    (4) List all tasks
                    (5) List based on priority
                    (0) Exit""");
        int choice = input.nextInt();
        input.nextLine();
        while(choice != 0) {
            switch (choice) {
                case 1:
                    System.out.println("Enter a title, description and priority of a task(1-5) of the Task");
                    Task task = new Task(input.nextLine(), input.nextLine(), input.nextInt());
                    input.nextLine();
                    addTask(task);
                    break;

                case 2:
                    System.out.println("Which task would you like to remove (number)");
                    int indexInput = input.nextInt();
                    input.nextLine();
                    removeTask(indexInput);
                    break;

                case 3:
                    System.out.println("Which task would you like to update (number)");
                    int updateIndex = input.nextInt();
                    input.nextLine();
                    updateTask(updateIndex);
                    break;

                case 4:
                    System.out.println(taskList);
                    break;

                case 5:
                    System.out.println("What priority should do you want to list 0-5");
                    int priorityNum = input.nextInt();
                    input.nextLine();
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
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
    public static void addTask(Task task){
        taskList.add(task);

    }
    public static void removeTask(int indexInput){
        taskList.remove(indexInput);

    }
    public static void updateTask(int updateIndex){
        System.out.println("Enter a title, description and priority of a task(1-5) of the Task");
        Task task = new Task(input.nextLine(), input.nextLine(), input.nextInt());
        input.nextLine();
        taskList.set(updateIndex,task);
    }
}