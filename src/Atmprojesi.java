import java.util.Scanner;

public class Atmprojesi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String userName , password ;
        int right = 3 ;
        int balance = 1500 ;
        int select ;

        while (right>0) {
            System.out.print("Kullanıcı adınızı giriniz : ");
            userName = input.nextLine();
            System.out.print("Parolanızı giriniz : ");
            password = input.nextLine();
            if (userName.equals("admin") && password.equals("admin123")) {
                System.out.println("Merhaba Exper Bankası'na hoşgeldiniz!");
                do{
                    System.out.println("1- Para Yatırma\n"+"2- Para Çekme\n"+"3- Bakiye Sorgulama\n"+"4- Çıkış Yap");
                    System.out.print("Lütfen yapmak istediğiniz işlemi seçiniz : ");
                    switch (select = input.nextInt()) {
                        case 1:
                            System.out.print("Yüklemek istediğiniz miktar : ");
                            int price = input.nextInt();
                            balance += price;
                            break;
                        case 2:
                            System.out.print("Para çekmek istediğiniz miktar : ");
                            int price2 =  input.nextInt();
                            if (price2 > balance) {
                                System.out.println("Bakiyeniz yetersiz. Güncel Bakiyeniz : " + balance);
                            }else {
                                balance -= price2;
                            }
                            break;
                        case 3:
                            System.out.println("Bakiyeniz : " + balance);
                    }

                }while (select != 4);
                System.out.println("Tekrar görüşmek üzere .");
                break;
            }else{
                right--;
                System.out.println("Hatalı kullanıcı adı veya şifre girdiniz.Tekrar deneyiniz : ");
                if (right==0) {
                    System.out.println("Hesabınız bloke edilmiştir ! Lütfen banka ile iletişime geçiniz . ");
                }else {
                    System.out.println("Kalan hakkınız : " + right);
                }
            }
        }
    }
}
