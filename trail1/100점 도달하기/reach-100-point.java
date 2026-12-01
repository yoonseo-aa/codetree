import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n <= 100){
            if(n >= 90){
                System.out.printf("%c ",'A');
            }else if(n >= 80){
                System.out.printf("%c ",'B');
            }else if(n >= 70){
                System.out.printf("%c ",'C');
            }else if(n >= 60){
                System.out.printf("%c ",'D');
            }else{
                System.out.printf("%c ",'F');
            }
            n++;
        }
    }
}