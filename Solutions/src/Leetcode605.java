import java.util.*;

public class Leetcode605 {
    public boolean CanPlaceFlowers(int[] flowerbed, int n) {
        for (int i = 0; i < flowerbed.length; i++) {

            if (n == 0) {
                return true;
            }

            boolean left = i == 0 || flowerbed[i - 1] == 0;
            boolean right = i == flowerbed.length - 1 || flowerbed[i + 1] == 0;

            if (left && right && flowerbed[i] == 0) {
                flowerbed[i] = 1;
                n--;
            }
        }

        return n <= 0;
    }

    void main() {
        int[] flowerbed = {1, 0, 0, 0, 1};
        int n = 1;

        System.out.println(CanPlaceFlowers(flowerbed, n));
    }
}
