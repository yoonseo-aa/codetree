import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int threeCnt = 0;
        int fiveCnt = 0;
        for(int i = 1; i <= 10;i++){
            int n = sc.nextInt();
            if(n % 3 == 0){
                threeCnt++;
            }
            if(n%5 == 0){
                fiveCnt++;
            }
        }

        System.out.printf("%d %d", threeCnt, fiveCnt);
    }
}