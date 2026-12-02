import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cnt = 0;
        while(true){
            int n = sc.nextInt();
            if(n % 2 != 0){
                continue;
            }else{
                n /= 2;
                System.out.println(n);
                cnt++;
                if(cnt == 3){
                    break;
                }
                
            }
        }
    }
}