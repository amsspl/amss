import java.util.*;

public class ToDoTracker {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<String> todos = new ArrayList<>();

        System.out.println("Welcome to the Todo Tracker");

        while (true) {

            System.out.println("\n1. Add todo");
            System.out.println("2. View todos");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                git --version
                while (true) {

                    System.out.print("Enter todo: ");
                    String todo = scanner.nextLine();
                    todos.add(todo);

                    System.out.print("Add another todo? (y/n): ");
                    String answer = scanner.nextLine();

                    if (answer.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            }

            else if (choice == 2) {

                if (todos.isEmpty()) {
                    System.out.println("No todos yet!");
                }

                else {
                    System.out.println("\nYour todos:");

                    for (int i = 0; i < todos.size(); i++) {
                        System.out.println((i + 1) + ". " + todos.get(i));
                    }
                }
            }

            else if (choice == 3) {
                System.out.println("Goodbye!");
                break;
            }

            else {
                System.out.println("Invalid option");
            }
        }
    }
}