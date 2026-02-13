import java.sql.SQLOutput;
import java.util.*;

public class GCDofStrings {
    public static String gcdOfStrings(String str1, String str2) {

        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        int gcdLength = gcd(str1.length(), str2.length());

        return str1.substring(0, gcdLength);
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static void main() {
        String str1 = "ABABAB";
        String str2 = "ABAB";

        System.out.println(gcdOfStrings(str1, str2));

        str1 = "LEET";
        str2 = "CODE";
        System.out.println(gcdOfStrings(str1, str2));

        str1 = "ABCABC";
        str2 = "ABC";
        System.out.println(gcdOfStrings(str1, str2));

        str1 = "AAAAAB";
        str2 = "AAA";
        System.out.println(gcdOfStrings(str1, str2));
    }
}
