package org.example;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<>();
    private int nextid = 1;
    Scanner scanner = new Scanner(System.in);

    // ADD

    public void addTask(String description, String status){
        if (description == null || description.trim().isEmpty()){
            System.out.print("Please enter description");
            return;
        }

        Task Task = new Task(nextid++ , description,status);

        tasks.add(Task);

        System.out.print("Add success");
    }

    // list task

    public void listTask(){
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (Task task : tasks) {
            task.display();
        }
    }

    private Task findTask(int id){
        for ( Task task : tasks){
            if (task.getId() == id){
                return task;
            }
        }
        return null;
    }

    public  void updateTask(int id, String description, String status){
        Task task = findTask(id);

        if (task == null){
            System.out.print("no task found");
            return;
        }

        if (description == null || description.trim().isEmpty()){
            System.out.print("Please enter description");
            return;
        }

        task.setDesStatus(description, status);
        System.out.print("Update success");
    }

    public void removeTask(int id){
        Task task = findTask(id);
        if (task == null){
            System.out.print("no task found");
            return;
        }
        id--;

        tasks.remove(id);
        System.out.print("remove success");
    }

    public void markTask(int id, String status){
        Task task = findTask(id);


        if (task == null){
            System.out.print("no task found");
            return;
        }

        task.setStatus(status);
        System.out.println("mark sussecc");
    }

    public void listTaskByMark(String status){
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        boolean found = true;

        for (Task task : tasks) {
            if (task.getStatus().equalsIgnoreCase(status)) {
                task.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No tasks found with status: " + status);
        }
    }


}
