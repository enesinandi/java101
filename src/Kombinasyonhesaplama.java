import java.util.Scanner;

public class Kombinasyonhesaplama {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("C(n,r) olmak üzere ");    //  C(n,r) = n! / (r! * (n-r)!)
        System.out.print("n: ");
        int n = inp.nextInt();
        System.out.print("r: ");
        int r = inp.nextInt();
        int total = 1 , total2 = 1 , total3 = 1 ;
        int m = n - r ;



        for (int i = 1; i <= n; i++) {
            total *= i;
        }

        for (int j = 1; j <= r; j++) {
            total2 *= j;
        }

        for (int k = 1; k <= m; k++) {
            total3 *= k;
        }

        int fac = total / (total2 * total3);
        System.out.println("Kombinasyon Hesabınız : "  + fac);

    }
}
