import java.util.Scanner;

public class Sinifigecmedurumu {
    public static void main(String[] args){
        int mat , fen , turkce , sosyal ;
        Scanner inp = new Scanner (System.in);

        System.out.print("Matematik notunuz :");
        mat = inp.nextInt();
        System.out.print("Fen notunuz :");
        fen = inp.nextInt();
        System.out.print("Türkçe notunuz:");
        turkce = inp.nextInt();
        System.out.print("Sosyal notunuz :");
        sosyal = inp.nextInt();

        double toplam , toplamDers = 4 ;
        toplam = ( mat + fen + turkce + sosyal );

            if (mat <0  || mat >100){
                toplam = toplam - mat;
                toplamDers-- ;
            }
            if (fen <0  || fen >100){
                toplam = toplam - fen;
                toplamDers-- ;
            }
            if (turkce <0  || turkce >100){
                toplam = toplam - turkce;
                toplamDers-- ;
            }
            if (sosyal <0  || sosyal >100){
                toplam = toplam - sosyal;
                toplamDers-- ;
            }

            double notOrt = (toplam / toplamDers) ;
            System.out.println("Not ortalamanız : " + notOrt);

        if (notOrt >= 55){
            System.out.println("Sınıfı Geçtiniz !");
        }else{
            System.out.println("Sınıfta Kaldınız ! ");
        }

    }

}
