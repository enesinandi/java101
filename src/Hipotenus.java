import java.util.Scanner;

public class Hipotenus {
    public static void main(String[] args) {
        double c ;
        int a , b ;
        Scanner input = new Scanner(System.in);

        System.out.print("Lütfen dik üçgenin 1. kenarının uzunluğunu giriniz: ");
        a = input.nextInt();
        System.out.print("Lütfen dik üçgenin 2. kenarının uzunluğunu giriniz: ");
        b = input.nextInt();

        c = Math.sqrt(a*a + b*b) ;
        System.out.print("İşte dik üçgeninizde hipotenüs uzunluğunuz: " + c );
    }
}