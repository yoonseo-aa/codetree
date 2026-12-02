import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sumVal = 0, cnt = 0;
        while(true){
            int n = sc.nextInt();
            if(n / 10 != 2){
                break;
            }
            sumVal += n;
            cnt++;
        }
        System.out.printf("%.2f",(double)sumVal/cnt);   
    }
}