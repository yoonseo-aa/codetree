import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), a = sc.nextInt();
        int b = 1;
        while(b <= n){
            if(b % a == 0){
                System.out.println(1);
            }else{
                System.out.println(0);
            }
            b++;
        }
    }
}