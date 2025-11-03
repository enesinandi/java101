import java.util.Scanner;

public class Mukemmelsayi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Bir sayı giriniz : ");
        int sayi = input.nextInt();
        int total = 0 ;
        String a ;

        for (int i = 1; i < sayi ; i++) {
            if (sayi%i == 0){
                total += i;
            }

        }
        a = (total == sayi) ? "Mükemmel sayıdır" : "Mükemmel sayı değildir" ;
        System.out.println(sayi +" "+ a);
    }
}
