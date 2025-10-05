import java.util.Scanner;

public class Vucutkitleindeks {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        double boy , kilo , indeks ;
        System.out.print("Lütfen boyunuzu giriniz : ");
        boy = inp.nextDouble( );
        System.out.print("Lütfen kilonuzu giriniz : ");
        kilo = inp.nextDouble();
        indeks = kilo / (boy * boy);
        System.out.print("Vucüt kitle indeksiniz : " + indeks );

    }
}
