import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        int i = a;
        while(i <= b){
            System.out.printf("%d ", i);
            i+= 2;
        } 
    }
}