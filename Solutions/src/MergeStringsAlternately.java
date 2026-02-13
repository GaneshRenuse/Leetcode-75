import java.util.*;

public class MergeStringsAlternately {
    static String mergeStringsAlternately(String str1, String str2) {
        StringBuilder Result = new StringBuilder();
        int length = Math.max(str1.length(), str2.length());

        for(int i = 0; i < length; i++){
            if(i < str1.length()){
                Result.append(str1.charAt(i));
            }
            if(i < str2.length()) {
                Result.append(str2.charAt(i));
            }
        }

        return Result.toString();
    }
    static void main() {
        String str1 = "abc";
        String str2 = "pqrwxy";

        System.out.println(mergeStringsAlternately(str1, str2));
    }
}
