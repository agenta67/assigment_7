import java.util.ArrayList;
import java.util.Scanner;
public class TaskD {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Double> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            double a = in.nextDouble();
            numbers.add(a);
        }
        int count = 0;
        double sum = 0;
        for (int i = 0; i < n; i++) {
            if (numbers.get(i) < 0) {
                count++;
                sum += numbers.get(i);
            }
        }
        System.out.printf("%d %.2f\n", count, sum);
    }
}