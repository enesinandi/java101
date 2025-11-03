import java.util.Scanner;

public class Uslusayihesaplama {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n , k ;
        System.out.print("Tabanı giriniz : ");
        n = sc.nextInt();
        System.out.print("Üssü giriniz : ");
        k = sc.nextInt();
        int total = 1 ;

        for (int i = 1 ; i <= k  ; i++   ) {
            total *= n;
        }

        System.out.print("Cevap : " + total);

    }
}
