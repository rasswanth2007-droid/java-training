import java.util.Scanner;

public class day2_q3 {
    public static void main(String[] args) {
        System.out.print("Enter 1st number: ");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int num2 = sc.nextInt();
        if(num1>num2) {
            System.out.println(num1 + " is greater than " + num2);
        } else if(num1<num2) {
            System.out.println(num1 + " is less than " + num2);
        } else {
            System.out.println(num1 + " is equal to " + num2);
        }
    }
}