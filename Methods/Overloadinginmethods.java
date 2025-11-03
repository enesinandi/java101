public class Overloadinginmethods {
    static void print(int a,int b){
        System.out.println(a+b);
    }

    static void print (double a , int b){
        System.out.println(a+b);
    }

    static void print(int a, double b , double c){
        System.out.println((c *b) + a);
    }

    public static void main(String[] args) {
        print(1,2);
        print(2.12,3);
        print(1,2.5,3.5);
    }
}
