import java.util.*;

public class GCDofStrings {
    public String gcdOfStrings(String str1, String str2) {
        if(!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        int lenGCD = gcd(str1.length(), str2.length());

        return str1.substring(0, lenGCD);
    }

    private int gcd(int len1, int len2){
        while (len2 != 0){
            int temp = len1 % len2;
            len1 = len2;
            len2 = temp;
        }

        return len1;
    }

    void main() {
        String str1 = "ABABAB";
        String str2 = "ABAB";

        System.out.println(gcdOfStrings(str1, str2));

        str1 = "LEET";
        str2 = "CODE";
        System.out.println(gcdOfStrings(str1, str2));

        str1 = "ABCABC";
        str2 = "ABC";
        System.out.println(gcdOfStrings(str1, str2));

        str1 = "AAAAA";
        str2 = "AAA";
        System.out.println(gcdOfStrings(str1, str2));
    }
}
