package S12;

public class Sum {

    // 1+2+3+4+5...n
    public static int sum1toN(int n){
        if(n==1){
            return n;
        }

        return n + sum1toN(n-1);
    }

    // n 5

    // n + sum1toN(4)

    static void main() {
        int n=5;
        System.out.println(sum1toN(n));
    }
}
