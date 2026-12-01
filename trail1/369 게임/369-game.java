import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int g = 1;
        while(g <= n){
            if(g % 3 == 0 || (g % 10 != 0 && g % 10 % 3 == 0)){
                System.out.printf("0 ");
            }else if(g >= 30 && g < 40 || g >= 60 && g < 70 || g >= 90 && g < 100){
                System.out.printf("0 ");
            }else{
                System.out.printf("%d ", g);
            }
            g++;
        }
    }
}