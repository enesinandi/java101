import java.util.Scanner;

public class Ucakbiletifiyatihesaplama {
    public static void main(String[] args) {
        int yas , yTip ;
        double tutar , indirimliTutar , toplamFiyat , mesafe;
        double kckYas = 0.5 , gncYas = 0.1 , ileriYas = 0.2 , gidisdonus = 0.2 ;

        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen yolculuk tipini seçiniz ( 1 => Tek yön , 2 => Gidiş-Dönüş ) : ");
        yTip = input.nextInt();

        switch(yTip){
            case 1:
                System.out.print("Lütfen kilometre türünden mesafeyi giriniz : ");
                mesafe = input.nextDouble();
                tutar = mesafe * 0.1;
                System.out.print("Lütfen yaşınızı giriniz : ");
                yas = input.nextInt();
                if ( yas >= 0 && yas <= 12){
                    indirimliTutar = kckYas * tutar;
                    toplamFiyat = tutar -  indirimliTutar;
                    System.out.print("Ödeyeceğiniz tutar : "+toplamFiyat+" TL");
                }else if (yas > 12 && yas <= 24){
                    indirimliTutar = gncYas * tutar;
                    toplamFiyat = tutar -  indirimliTutar;
                    System.out.print("Ödeyeceğiniz tutar : "+toplamFiyat+" TL");
                }else if (yas > 24 && yas <= 65){
                    System.out.print("Ödeyeceğiniz tutar : "+tutar+" TL");
                }else if (yas > 65 ){
                    indirimliTutar = ileriYas * tutar;
                    toplamFiyat = tutar - indirimliTutar;
                    System.out.print("Ödeyeceğiniz tutar : "+toplamFiyat+" TL");
                }else {
                    System.out.print("Hatalı giriş yaptınız ! ");
                }
                break;
            case 2:
                System.out.print("Lütfen kilometre türünden mesafeyi giriniz : ");
                mesafe = input.nextDouble();
                tutar = mesafe * 0.1;
                System.out.print("Lütfen yaşınızı giriniz : ");
                yas = input.nextInt();
                if ( yas >= 0 && yas <= 12){
                    indirimliTutar = (tutar * kckYas)-( tutar * gidisdonus);
                    toplamFiyat = tutar -  indirimliTutar;
                    System.out.print("Ödeyeceğiniz tutar : "+toplamFiyat+" TL");
                }else if (yas > 12 && yas <= 24){
                    indirimliTutar = (tutar * gncYas )-( tutar * gidisdonus);
                    toplamFiyat = tutar -  indirimliTutar;
                    System.out.print("Ödeyeceğiniz tutar : "+toplamFiyat+" TL");
                }else if (yas > 24 && yas <= 65){
                    indirimliTutar = gidisdonus * tutar;
                    toplamFiyat = tutar - indirimliTutar;
                    System.out.print("Ödeyeceğiniz tutar : "+toplamFiyat+" TL");
                }else if (yas > 65 ){
                    indirimliTutar = (ileriYas * tutar) - (tutar * gidisdonus) ;
                    toplamFiyat = tutar -  indirimliTutar;
                    System.out.print("Ödeyeceğiniz tutar : "+toplamFiyat+" TL");
                }else {
                    System.out.print("Hatalı veri girdiniz ! ");
                }
                break;
        }


    }
}
