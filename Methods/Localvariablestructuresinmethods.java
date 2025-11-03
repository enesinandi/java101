public class Localvariablestructuresinmethods {
    static void sum (int a,int b){
        a = 25 ;
        System.out.println(a);
    }

    static void dif (){
        int a = 15 ;
        System.out.println(a);
    }
    public static void main (String[] args) {
        int a = 20;
        int b = 30;
        System.out.println(a);
        sum(a,b);
        dif();
        System.out.println(a);
    }
}
