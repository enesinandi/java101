import java.util.Scanner;

public class Teksayilarintoplami {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int number ;
        int total = 0 ;

        do{
            System.out.print("Bir sayı giriniz : ");
            number = inp.nextInt();
            if ( number % 2 == 1 ){
                total += number;
            }
        }while (number > 0);

        System.out.println("Toplam : " + total);
    }
}
