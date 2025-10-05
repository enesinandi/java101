import java.util.Scanner;

public class Daireninalanivecevresi {
    public static  void main(String args[]) {
        double r ;
        Scanner inp = new Scanner(System.in);
        System.out.print("Lütfen yarıçapı giriniz : ");
        r = inp.nextDouble();
        double pi = 3.14 , alan , cevre ;
        alan = pi * r * r ;
        cevre = 2 * pi * r ;
        System.out.println("Dairenin alanı : " + alan );
        System.out.println("Dairenin çevresi : " + cevre );

    }
}
