import java.util.Scanner;

public class Ciftsayibulma {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int k ;

        System.out.print("Lütfen bir sayı giriniz : ");
        k = inp.nextInt();

        for(int i=1 ; i<= k ; i++){
            if (!(i%2==0)){
                continue;
            }
            System.out.println(i);
        }

    }
}
