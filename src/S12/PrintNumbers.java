package S12;

public class PrintNumbers {

    public static void print1ton(int n){
        for(int i=1;i<=n;i++){
            System.out.println(i);
        }
    }

    public static void print1tonrecursively(int n){
        if(n==0){
            return;
        }
        print1tonrecursively(n-1);
        System.out.println(n);
    }

    public static void printnto1recursively(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        printnto1recursively(n-1);
    }

    //main -> p(5) -> p(4) -> p(3) -> p(2) -> p(1) ->  p(0)
    //return to main      5      4        3       2      <-  1    <-

    static void main() {
        System.out.println("Printing numbers");
        print1ton(5);
        System.out.println("Printing done");


        print1tonrecursively(5);
        System.out.println("Printing done");

        printnto1recursively(5);
    }
}

// how to write the recursion
// how to end the recrusion - base case
// recrtusion - smaller - very simple way
