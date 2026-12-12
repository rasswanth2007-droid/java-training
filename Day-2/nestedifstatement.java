import java.util.Scanner;

public class nestedifstatement {
    public static void main(String[] args) {
        System.out.print("Enter your age: ");
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        if(num>0) {
            if(num>=18) {
                System.out.println("You are eligible to vote");
            } else {
                System.out.println("You are not eligible to vote");
            }
        } else {
            System.out.println("Invalid age");
        }
    }
}
