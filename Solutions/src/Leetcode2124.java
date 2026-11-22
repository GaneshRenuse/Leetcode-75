public class Leetcode2124 {
    public static boolean checkString(String s) {
        boolean seenB = false;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'b') {
                seenB = true;
            } else if (s.charAt(i) == 'a' && seenB) {
                return false;
            }
        }

        return true;
    }
    static void main() {
        String s = "aaabbb";
        System.out.println(checkString(s));

        s = "abab";
        System.out.println(checkString(s));

        s = "bbb";
        System.out.println(checkString(s));

        s = "aaa";
        System.out.println(checkString(s));
    }
}
