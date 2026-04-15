import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Task> tasks = loadTasks();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- TASK MANAGER V3 ---");
            System.out.println("1. Add task");
            System.out.println("2. View all tasks");
            System.out.println("3. Mark task as done");
            System.out.println("4. Remove task");
            System.out.println("5. Exit");
            System.out.println("6. Search tasks");
            System.out.println("7. Show completed tasks");
            System.out.println("8. Show not completed tasks");

            System.out.print("Choose option: ");
            String input = scanner.nextLine();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number between 1 and 8.");
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter task: ");
                String title = scanner.nextLine().trim();

                if (title.isEmpty()) {
                    System.out.println("Task cannot be empty.");
                    continue;
                }

                if (title.length() > 50) {
                    System.out.println("Task is too long. Max 50 characters.");
                    continue;
                }

                if (title.contains("|")) {
                    System.out.println("Task cannot contain the | symbol.");
                    continue;
                }

                Task newTask = new Task(title);
                tasks.add(newTask);
                saveTasks(tasks);

                System.out.println("Task added!");

            } else if (choice == 2) {
                System.out.println("\nYour tasks:");

                if (tasks.isEmpty()) {
                    System.out.println("No tasks yet.");
                } else {
                    for (int i = 0; i < tasks.size(); i++) {
                        Task task = tasks.get(i);
                        String status;

                        if (task.done) {
                            status = "[DONE]";
                        } else {
                            status = "[NOT DONE]";
                        }

                        System.out.println((i + 1) + ". " + status + " " + task.title);
                    }
                }

            } else if (choice == 3) {
                if (tasks.isEmpty()) {
                    System.out.println("There are no tasks to mark as done.");
                    continue;
                }

                System.out.print("Enter task number to mark as done: ");
                String doneInput = scanner.nextLine();

                int index;
                try {
                    index = Integer.parseInt(doneInput) - 1;
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                if (index >= 0 && index < tasks.size()) {
                    if (tasks.get(index).done) {
                        System.out.println("Task is already marked as done.");
                    } else {
                        tasks.get(index).done = true;
                        saveTasks(tasks);
                        System.out.println("Task marked as done!");
                    }
                } else {
                    System.out.println("Invalid number!");
                }

            } else if (choice == 4) {
                if (tasks.isEmpty()) {
                    System.out.println("There are no tasks to remove.");
                    continue;
                }

                System.out.print("Enter task number to remove: ");
                String removeInput = scanner.nextLine();

                int index;
                try {
                    index = Integer.parseInt(removeInput) - 1;
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                if (index >= 0 && index < tasks.size()) {
                    tasks.remove(index);
                    saveTasks(tasks);
                    System.out.println("Task removed!");
                } else {
                    System.out.println("Invalid number!");
                }

            } else if (choice == 5) {
                System.out.println("Goodbye!");
                break;

            } else if (choice == 6) {
                if (tasks.isEmpty()) {
                    System.out.println("No tasks available to search.");
                    continue;
                }

                System.out.print("Enter keyword to search: ");
                String keyword = scanner.nextLine().trim().toLowerCase();

                if (keyword.isEmpty()) {
                    System.out.println("Search keyword cannot be empty.");
                    continue;
                }

                boolean found = false;
                System.out.println("\nSearch results:");

                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);

                    if (task.title.toLowerCase().contains(keyword)) {
                        String status;

                        if (task.done) {
                            status = "[DONE]";
                        } else {
                            status = "[NOT DONE]";
                        }

                        System.out.println((i + 1) + ". " + status + " " + task.title);
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("No matching tasks found.");
                }

            } else if (choice == 7) {
                if (tasks.isEmpty()) {
                    System.out.println("No tasks available.");
                    continue;
                }

                boolean found = false;
                System.out.println("\nCompleted tasks:");

                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);

                    if (task.done) {
                        System.out.println((i + 1) + ". [DONE] " + task.title);
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("No completed tasks found.");
                }

            } else if (choice == 8) {
                if (tasks.isEmpty()) {
                    System.out.println("No tasks available.");
                    continue;
                }

                boolean found = false;
                System.out.println("\nNot completed tasks:");

                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);

                    if (!task.done) {
                        System.out.println((i + 1) + ". [NOT DONE] " + task.title);
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("No not completed tasks found.");
                }

            } else {
                System.out.println("Invalid option!");
            }
        }
    }

    public static ArrayList<Task> loadTasks() {
        ArrayList<Task> tasks = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("tasks.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length == 2) {
                    String title = parts[0];
                    boolean done = Boolean.parseBoolean(parts[1]);

                    tasks.add(new Task(title, done));
                }
            }

        } catch (IOException e) {
            System.out.println("No saved tasks found.");
        }

        return tasks;
    }

    public static void saveTasks(ArrayList<Task> tasks) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("tasks.txt"))) {
            for (Task task : tasks) {
                writer.write(task.title + "|" + task.done);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }
}