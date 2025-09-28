import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Task> tasks = new ArrayList<>();
    static DateTimeFormatter tf = DateTimeFormatter.ofPattern("HH:mm");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("Astronaut Daily Schedule Organizer");
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Remove Task");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear newline

            switch (choice) {
                case 1 -> addTask(sc);
                case 2 -> viewTasks();
                case 3 -> removeTask(sc);
                case 0 -> running = false;
                default -> System.out.println("Invalid choice!");
            }
        }
        System.out.println("Goodbye!");
    }

    static void addTask(Scanner sc) {
        try {
            System.out.print("Enter description: ");
            String desc = sc.nextLine();

            System.out.print("Enter start time (HH:mm): ");
            LocalTime start = LocalTime.parse(sc.nextLine(), tf);

            System.out.print("Enter end time (HH:mm): ");
            LocalTime end = LocalTime.parse(sc.nextLine(), tf);

            if (!start.isBefore(end)) {
                System.out.println("Start time must be before end time.");
                return;
            }

            // check overlap
            for (Task t : tasks) {
                if (start.isBefore(t.end) && end.isAfter(t.start)) {
                    System.out.println("Overlaps with existing task: " + t);
                    return;
                }
            }

            tasks.add(new Task(desc, start, end));
            System.out.println("Task added.");
        } catch (Exception e) {
            System.out.println("Invalid input. Try again.");
        }
    }

    static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled.");
            return;
        }
        System.out.println("Today's Schedule:");
        tasks.sort((a, b) -> a.start.compareTo(b.start));
        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    static void removeTask(Scanner sc) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to remove.");
            return;
        }
        viewTasks();
        System.out.print("Enter index to remove (1,2,3...): ");
        int idx = sc.nextInt() - 1;
        if (idx >= 0 && idx < tasks.size()) {
            System.out.println("Removed: " + tasks.remove(idx));
        } else {
            System.out.println("Invalid index.");
        }
    }
}
