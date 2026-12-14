import java.util.ArrayList;
import java.util.Scanner;
public class TaskC {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        ArrayList<Integer> list1 = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            list1.add(a);
        }
        ArrayList<Integer> list2 = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            int b = in.nextInt();
            list2.add(b);
        }
        for (int i = 0; i < m; i++) {
            list1.add(list2.get(i));
        }
        for (int i = 0; i < list1.size(); i++) {
            System.out.print(list1.get(i) + " ");
        }
    }
}