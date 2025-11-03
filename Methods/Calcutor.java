import java.util.Scanner ;

public class Calcutor {

    static int plus(int a, int b){
        int result = a + b ;
        System.out.println("Toplam : " + result);
        return result ;
    };

    static int minus(int a, int b){
        int result = a - b ;
        System.out.println("Sonuç : " + result);
        return result;
    }

    static int multi(int a, int b){
        int result = a * b;
        System.out.println("Çarpım : " + result);
        return result;
    }

    static int divide(int a, int b){
        int result = a / b ;
        System.out.println("Bölüm : " + result);
        return result;
    }

    static int power(int a, int b){
        int result = 1 ;
        for (int i = 1 ; i <= b  ; i++   ) {
            result *= a;
        }

        System.out.print("Cevap : " + result);

        return result ;
    }

    static int mode(int a, int b){
        int result =  a % b ;
        System.out.println("Modul : " + result);
        return result;
    }

    static void Rectagle(int a , int b){
        int area = a * b ;
        int environment = (a + b) * 2 ;
        System.out.println("Alanı : " + area);
        System.out.println("Çevresi : " + environment);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int select;

        String menu = "1- Toplama İşlemi\n"
                + "2- Çıkarma İşlemi\n"
                + "3- Çarpma İşlemi\n"
                + "4- Bölme işlemi\n"
                + "5- Üslü Sayı Hesaplama\n"
                + "6- Mod Alma\n"
                + "7- Dikdörtgen Alan ve Çevre Hesabı\n"
                + "0- Çıkış Yap";

        do {
            System.out.println(menu);
            System.out.println("Lütfen bir işlem seçiniz : ");
            select = sc.nextInt();
            System.out.println("Lütfen ilk sayıyı giriniz : ");
            int a = sc.nextInt();
            System.out.println("Lütfen ikinci sayıyı giriniz : ");
            int b = sc.nextInt();

            switch (select) {
                case 1:
                    plus(a,b);
                    break;
                case 2:
                    minus(a,b);
                    break;
                case 3:
                    multi(a,b);
                    break;
                case 4:
                    divide(a,b);
                    break;
                case 5:
                    power(a,b);
                    break;
                case 6:
                    mode(a,b);
                    break;
                case 7:
                    Rectagle(a,b);
                    break;
                default:
                    System.out.println("Yanlış bir değer girdiniz , Tekrar deneyiniz !");

            }
        }while (select != 0 );
    }
}
