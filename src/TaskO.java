import java.util.Scanner;
public class TaskO {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        long[] x = new long[n];
        for (int i = 0; i < n; i++) {
            x[i] = in.nextLong();
        }
        long minDiff = Long.MAX_VALUE;
        int idx1 = 1;
        int idx2 = 2;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long diff = Math.abs(x[i] - x[j]);
                if (diff < minDiff) {
                    minDiff = diff;
                    idx1 = i + 1;
                    idx2 = j + 1;
                }
            }
        }
        System.out.println(minDiff);
        System.out.println(idx1 + " " + idx2);
    }
}