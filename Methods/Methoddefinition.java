public class Methoddefinition {
    static int power (int base, int exp){
        int result = 1;
        for (int i = 1; i <= exp; i++) {
            result *= base;
        }
        return result;
    }
    public static void main(String[] args) {
        int case1 = power(2, 3);
        System.out.println(case1);


        int n1 = 3, n2 = 4;
        int case2 = power(n1,n2);
        System.out.println(case2);


        System.out.println(power(2,3));
    }
}
