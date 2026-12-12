package S12;

public class Factorial {

    public static int factorial(int n){
        if(n<0){
            return -1;
        }
        if(n==0 || n==1){
            return 1;
        }
        return n*factorial(n-1);
    }


    static void main() {
        int n = 6;
        System.out.println(factorial(n));
    }
}
