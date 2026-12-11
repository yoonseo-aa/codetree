import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int sum = 0, cnt = 0; 
        double avg = 0;
        boolean satistied = false;
        for(int i = 0; i < 10; i++){
            arr[i] = sc.nextInt();
            if(arr[i] >= 250){
                satistied = true;
                break;
            }
            cnt++;
            sum += arr[i];
        }

        System.out.printf("%d %.1f", sum, (double)sum/cnt);
    }
}