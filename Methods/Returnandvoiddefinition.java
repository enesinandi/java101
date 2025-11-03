public class Returnandvoiddefinition {
    static int sum(int a, int b){
        return a+b;
    }
    public static void main(String[] args) {
        int result = sum(1,2);
        System.out.println(result);
        System.out.println(sum(1,3));
        int totalSum = result + sum(6,9);
        System.out.println(totalSum);

    }
}
