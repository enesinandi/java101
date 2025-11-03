import java.util.Scanner;

public class Cinzodyagi {
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        int yil , kalan;
        String a = "Çin Zodyağı Burcunuz : " ;
        System.out.print("Lütfen doğum yılınızı giriniz : ");
        yil = inp.nextInt();

        kalan = yil % 12 ;

        switch(kalan) {
            case 0:
                System.out.println(a + "Maymun");
                break;
            case 1:
                System.out.println(a + "Horoz");
                break;
            case 2:
                System.out.println(a + "Köpek");
                break;
            case 3:
                System.out.println(a + "Domuz");
                break;
            case 4:
                System.out.println(a + "Fare");
                break;
            case 5:
                System.out.println(a + "Öküz");
                break;
            case 6:
                System.out.println(a + "Kaplan");
                break;
            case 7:
                System.out.println(a + "Tavşan");
                break;
            case 8:
                System.out.println(a + "Ejderha");
                break;
            case 9:
                System.out.println(a + "Yılan");
                break;
            case 10:
                System.out.println(a + "At");
                break;
            case 11:
                System.out.println(a + "Koyun");
                break;
            default:
                System.out.print("Hatalı giriş yaptınız ! Lütfen tekrar deneyiniz . ");
                break;
        }
    }
}
