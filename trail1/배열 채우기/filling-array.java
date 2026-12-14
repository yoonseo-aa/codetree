import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];
        int count = 0;

        for (int i = 0; i < 10; i++) {
            int x = sc.nextInt();
            if (x == 0) {
                break;
            }
            arr[count++] = x;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = count - 1; i >= 0; i--) {
            sb.append(arr[i]);
            if (i > 0) {
                sb.append(" ");
            }
        }
        System.out.println(sb);
    }
}