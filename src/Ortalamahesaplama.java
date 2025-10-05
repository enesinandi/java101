import java.sql.SQLOutput;
import java.util.Scanner ;

public class Ortalamahesaplama {
    public static void main(String[] args) {
        int mat , fizik , kimya , turkce , tarih , muzik ;
        Scanner input = new Scanner(System.in);

        System.out.print("Matematik Notunuz : ");
        mat = input.nextInt();

        System.out.print("Fizik Notunuz : ");
        fizik = input.nextInt();

        System.out.print("Kimya Notunuz : ");
        kimya = input.nextInt();

        System.out.print("Türkçe Notunuz : ");
        turkce = input.nextInt();

        System.out.print("Müzik Notunuz : ");
        muzik = input.nextInt();

        System.out.print("Tarih Notunuz : ");
        tarih = input.nextInt();

        int toplamnot = ( mat + fizik + kimya + turkce + tarih + muzik );
        double ortalama = toplamnot / 6 ;
        System.out.println("Ortalama Notunuz: " + ortalama );

        String a = (ortalama >=  60) ?  "Geçtiniz" :  "Kaldınız" ;
        System.out.println(a);

    }
}