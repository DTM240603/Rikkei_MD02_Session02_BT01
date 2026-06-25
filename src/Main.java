import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.println("Nhập n: ");
            n = sc.nextInt();

            if (n <= 0){
                System.err.println("Số nhập vào không hợp lệ");
            }

        } while (n <= 0);
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            System.out.println("i = " + i);
            sum += i;
        }
        System.out.printf("Tổng từ 1 đến %d là: %d",n ,sum);
    }
}