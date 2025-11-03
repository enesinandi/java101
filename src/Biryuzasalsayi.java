public class Biryuzasalsayi {
    public static void main(String[] args) {

        System.out.println("1 ile 100 arasındaki asal sayılar : ");

        int i = 2 ;
        while (i <= 100) {
            int sayac = 0 ;

            for (int j = 1; j <= i; j++) {
                if (i%j==0) {
                    sayac++;
                }
            }
            if (sayac == 2) {
                System.out.print(i + " ");
            }
        i++;
        }

    }
}
