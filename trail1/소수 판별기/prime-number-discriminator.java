import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean decimal = true;
        for(int i = 2; i < n; i++){
            if(n % i == 0){
                decimal = false;
            }
        }
        System.out.print(decimal ? 'P' : 'C');
    }
}