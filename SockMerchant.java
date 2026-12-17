
import java.util.Scanner;

public class SockMerchant {

    static int sockMerchant(int n, int[] ar) {

        int pairs = 0;
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {

            if (visited[i])
                continue;

            int count = 1;

            for (int j = i + 1; j < n; j++) {

                if (ar[i] == ar[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            pairs += count / 2;
        }

        return pairs;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] ar = new int[n];

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        System.out.println(sockMerchant(n, ar));
    }
}
