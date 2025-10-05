import java.util.Scanner;

public class Basithesapmakinesi {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int num1 , num2 , select ;
        System.out.print("İlk sayıyı giriniz : ");
        num1 = inp.nextInt();
        System.out.print("İkinci sayıyı giriniz : ");
        num2 = inp.nextInt();

        System.out.println("1-Toplama\n2-Çıkarma\n3-Çarpma\n4-Bölme");
        System.out.print("Seçiminiz : ");
        select = inp.nextInt();

        switch (select) {
            case 1:  System.out.println("Toplama işlemi sonucu: " + (num1 + num2)) ;
                break;
            case 2:  System.out.println("Çıkarma işlemi sonucu: " + (num1 - num2)) ;
                break;
            case 3: System.out.println("Çarpma işlemi sonucu: " + (num1 * num2)) ;
                break;
            case 4:  if (num2 != 0 ) {
                System.out.println("Bölme işlemi sonucu: " + (num1 / num2));
            }else{
                System.out.println("Bir sayı sıfıra bölünemez !");
            }
                break;
                default: System.out.println("Hatalı seçim yaptınız. Lütfen tekrar giriniz.");
        }
    }
}
