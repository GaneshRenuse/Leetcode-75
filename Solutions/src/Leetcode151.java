import java.util.*;

class Leetcode151 {
    public String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        StringBuilder res = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            res.append(words[i]);
            if (i != 0) {
                res.append(" ");
            }
        }

        return res.toString();
    }

    void main() {
        String str1 = "this is that the";
        System.out.println(reverseWords(str1));
    }
}
