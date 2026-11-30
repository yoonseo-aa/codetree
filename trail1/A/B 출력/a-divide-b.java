import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=  new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        long d = a / b;
        System.out.print(d+".");
        long remainder = a % b;
        for(int i = 1; i <= 20; i++){
            remainder *= 10;
            System.out.print(remainder / b);
            remainder %= b;
        }
    }
}