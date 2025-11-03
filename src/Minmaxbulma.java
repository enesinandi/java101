import java.util.Scanner;

public class Minmaxbulma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Kaç tane sayı gireceksiniz : ");
        int n = sc.nextInt();
        int min = 1;
        int max = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(i + ". sayı : ");
            int num = sc.nextInt();
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }
        System.out.println("En küçük sayı : " + min);
        System.out.println("En büyük sayı : " + max);


    }
}
