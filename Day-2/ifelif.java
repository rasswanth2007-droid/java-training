import java.util.Scanner;

public class ifelif {
    public static void main(String[] args) {
        System.out.print("Enter your marks: ");
        Scanner sc = new Scanner(System.in);
        int mark = sc.nextInt();
        if(mark >= 90) {
            System.out.println("Grade: A");
        } else if(mark >= 80) {
            System.out.println("Grade: B");
        } else if(mark >= 70) {
            System.out.println("Grade: C");
        } else if(mark >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
        sc.close();
    }
}
