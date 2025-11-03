import java.util.Scanner;

public class Basecalculation {
    static int pow(int base, int power) {
        int result = 1;
        for (int i = 1; i <= power; i++) {
            result *= base;
        }
        return result;
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sonuc ;
        int base ;
        int power ;
        System.out.print("Üs hesabı için tabanı giriniz : ");
         base = sc.nextInt();
        System.out.print("Üs hesabı için kuvveti giriniz : ");
         power = sc.nextInt();

        sonuc = pow(base,power);
        System.out.println("Üs hesabınız : " + sonuc);
    }
}



