import java.util.Scanner;

public class eb_bill_calc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the units:");
        int units = sc.nextInt();
        if(units<0){
            System.out.println("Invalid input");
        }else if(units<=100){
            System.out.println("No charge");
        }else if(units>100&&units<=200){
            System.out.println("Charge: " + (units-100)*5);
        }else{
            System.out.println("Charge: " + (100*5 + (units-200)*10));
        }
        sc.close();
    }
}