import java.util.Scanner;

public class PatternCreation  {

    static void creation(int number) {
        System.out.print(number + " ");
        if (number <= 0) {
            return;
        }
        creation(number-5);
        System.out.print(number + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bir Sayı Giriniz : " );
        int number = sc.nextInt();
        creation(number);
    }
}
