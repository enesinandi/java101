import java.util.Scanner;

public class Manavkasa {
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        double aKilo , eKilo , dKilo , mKilo , pKilo , tutar ;
        System.out.print("Armut kaç kilo ? ");
        aKilo = inp.nextDouble();
        System.out.print("Elma kaç kilo ? ");
        eKilo = inp.nextDouble();
        System.out.print("Domates kaç kilo ? ");
        dKilo = inp.nextDouble();
        System.out.print("Muz kaç kilo ? ");
        mKilo = inp.nextDouble();
        System.out.print("Patlıcan kaç kilo ? ");
        pKilo = inp.nextDouble();

        tutar = (2.14 * aKilo)+(3.67 * eKilo)+(1.11 * dKilo)+(0.95 * mKilo)+(5 * pKilo);

        System.out.print("Toplam Tutar : " + tutar );


    }
}
