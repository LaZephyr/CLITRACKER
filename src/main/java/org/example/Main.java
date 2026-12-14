package org.example;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        TaskManager taskManager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        Task t1 = new Task(1, "Buy groceries");
        Task t2 = new Task(2, "Walk the dog");
        Task t3 = new Task(3, "Finish Java project");

        // Using Option A (varargs)
        taskManager.addTasks(t1, t2, t3);

        boolean running = true;
        int id;
        String description ="";
        String status = "";


        do {

            System.out.println("\n===== TASK TRACKER =====");
            System.out.println("1. List All Tasks");
            System.out.println("2. Add Task");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Mark Task");
            System.out.println("6. List Tasks By Status");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    taskManager.listTask();
                break;

                case "2":
                    System.out.print("Enter description: ");
                    description = scanner.nextLine();

                    taskManager.addTask(description, "todo");
                break;

                case "3":
                    System.out.print("Enter ID of task you wanna update : ");
                    id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Description : ");
                    description = scanner.nextLine();
                    System.out.print("Enter status : ");
                    status = scanner.nextLine();
                    taskManager.updateTask(id,description, status);
                break;

                case "4":
                    System.out.print("Enter ID of task you wanna delete : ");
                    id = Integer.parseInt(scanner.nextLine());
                    taskManager.removeTask(id);
                break;

                case "5":
                    System.out.print("Enter ID of task you wanna mark : ");
                    id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Status of task you wanna mark : ");
                    status = scanner.nextLine();
                    taskManager.markTask(id, status);
                break;

                case "6":
                    System.out.print("Enter Status of task you list : ");
                    status = scanner.nextLine();
                break;

                default: System.out.println("Invalid option!");
            }

            System.out.print("do you wanna continue?(Y/N) : ");
            String YN = scanner.nextLine();

            if (YN == "N" || YN == "n"){
                running = false;
            } else if (YN == "Y" || YN == "y") {
                running = true;

            }

        } while (running);


    }
}