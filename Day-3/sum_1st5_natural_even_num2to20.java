
public class sum_1st5_natural_even_num2to20 {
    public static void main(String[] args) {
        int i = 2;
        int sum = 0;
        while (i <= 20) {
            if (i % 2 == 0) {
                sum += i;
            }
            i++;
        }
        System.out.println("Sum of even numbers from 2 to 20 is " + sum);
    }
}
