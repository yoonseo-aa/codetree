import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sumVal = 0;
        for(int i =1; i <= n; i++){
            int num = sc.nextInt();
            sumVal += num;
        }
        System.out.printf("%d %.1f", sumVal, (double)sumVal/n);
    }
}