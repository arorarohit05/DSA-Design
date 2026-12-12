package S12;

public class ReverseAString {

    // r(abcd)
    //      r(bcd)  + a
    public static String reverse(String str){

        if(str.length() == 1){
            return str;
        }
        return reverse(str.substring(1)) + str.charAt(0);
    }

    // r(abcd)
    //    dcba
    //
    //.
    //

    static void main() {
        String str = "rohit";
        System.out.println(reverse(str)); // dcba
    }
}
