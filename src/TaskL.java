import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class TaskL {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> odds = new ArrayList<>();
        ArrayList<Integer> evens = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            if (a % 2 != 0) {
                odds.add(a);
            } else {
                evens.add(a);
            }
        }
        Collections.sort(odds);
        Collections.sort(evens, Collections.reverseOrder());
        for (int i = 0; i < odds.size(); i++) {
            System.out.print(odds.get(i) + " ");
        }
        for (int i = 0; i < evens.size(); i++) {
            System.out.print(evens.get(i) + " ");
        }
    }
}