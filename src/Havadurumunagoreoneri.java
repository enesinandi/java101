import java.util.Scanner;

public class Havadurumunagoreoneri {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int drc;
        System.out.print("Lütfen hava derecesini giriniz : ");
        drc = inp.nextInt();

        if (drc < 5) {
            System.out.print("Kayak yapabilirsiniz. ");
        }else if  (drc >= 5 && drc <= 10){
            System.out.print("Sinemaya gidebilirsiniz.");
        }else if (drc >= 10 && drc <= 15){
            System.out.print("Sinemaya ya da pikniğe gidebilirsiniz.");
        }else if (drc >= 15 && drc <= 25){
            System.out.print("Pikniğe gidebilirsiniz.");
        }else if (drc >= 25){
            System.out.print("Yüzmeye gidebilirsiniz.");
        }
    }
}