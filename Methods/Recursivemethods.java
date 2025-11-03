public class Recursivemethods {
    static int f(int a){
        if(a==1){
            return 1;
        }
        int result = f(a-1) + a ;
        System.out.println(result);
        return result ;
    }

    public static void main(String[] args) {
        f(5);
    }
}
