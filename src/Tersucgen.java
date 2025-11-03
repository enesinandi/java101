import javax.xml.transform.Source;
import java.util.Scanner;

public class Tersucgen {
    public static void main(String[] args) {
        System.out.println("Ters Üçgen Programına Hoşgeldiniz...");
        Scanner inp = new Scanner(System.in);

        System.out.print("Lütfen basamak sayısını giriniz:");
        int n = inp.nextInt();

        for (int i = n; i >= 1 ; i--) {

            for (int j = 0 ; j < (n-i); j++) {
                System.out.print(" ");

            }

            for ( int k = 0 ; k < (2*i) - 1 ; k++ ){
                System.out.print("*");
            }

            System.out.println(" ");
        }
    }
}
