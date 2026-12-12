import java.util.Scanner;

public class menu_dowhile {
    public static void main(String[] args) {
        int choice;
        Scanner s = new Scanner(System.in);
        do {
            System.out.println("Menu:");
            System.out.println("1. Option 1");
            System.out.println("2. Option 2");
            System.out.println("3. Option 3");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = s.nextInt();
        } while (choice != 4);
    }
}