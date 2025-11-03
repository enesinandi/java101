import java.util.Scanner;

public class Artikyil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int yil , kalan , kalan1 ;
        System.out.print("Lütfen yıl giriniz : ");
        yil = sc.nextInt();

        if ( yil % 100 == 0 ){
            if ( yil % 400 == 0 ){
                System.out.print( yil + " bir artık yıldır !");
            }else {
                System.out.print( yil + " bir artık yıl değildir !");
            }
        }else if ( yil % 4 == 0 ){
            System.out.print( yil + " bir artık yıldır !");
        }else{
            System.out.print( yil + " bir artık yıl değildir !");
        }

    }
}
