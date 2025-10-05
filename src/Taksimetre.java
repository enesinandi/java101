import java.util.Scanner;

public class Taksimetre {
    static void main() {
        int km;
        double perKm = 2.20 , total , startPrice = 10 ;
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen mesafeyi km cinsinden giriniz : ");
        km = input.nextInt();

        total = km * perKm ;
        total += startPrice;
        total = ( total < 20 ) ? 20 : total ;
        System.out.print("Toplam Tutar : " + total);

    }
}
