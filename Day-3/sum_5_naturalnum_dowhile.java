public class sum_5_naturalnum_dowhile {
    public static void main(String[] args) {
        int i = 1;
        int sum = 0;
        do {
            sum += i;
            i++;
        } while (i <= 5);
        System.out.println("\nSum of first 5 natural numbers is " + sum);
    }
}
