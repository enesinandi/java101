import java.util.Scanner;

public class Kdvhesaplama {
    public static void main(String[] args) {
        double tutar , kdvOran = 0.18 , kdvTutar , kdvliTutar ;
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen ücret giriniz : ");
        tutar = input.nextDouble();

        kdvTutar = tutar * kdvOran;
        kdvliTutar = kdvTutar + tutar;

        System.out.println("KDV'li ücret :" + kdvliTutar);
        System.out.println("KDV ücreti : "+ kdvTutar);
        System.out.println("KDV oranı : "+ kdvOran);
        System.out.println("KDV'siz ücret : "+ tutar);
    }
}