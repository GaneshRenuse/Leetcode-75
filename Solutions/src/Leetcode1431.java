import java.util.*;

public class Leetcode1431 {
    public List<Boolean> KidsWithCandies(int[] candies, int extraCandies) {
        int max = candies[0];
        for (int i = 1; i < candies.length; i++)
        {
            if (candies[i] > max)
                max = candies[i];
        }

        int size = candies.length;
        List<Boolean> result = new ArrayList<>();

        for (int candy : candies) {
            if (candy + extraCandies >= max) {
                result.add(true);
            } else {
                result.add(false);
            }
        }

        return result;
    }

    void main1(){
        int[] arr = {2, 3, 5, 1, 3};
        int extraCandies = 3;
        System.out.println(KidsWithCandies(arr, extraCandies));
    }
}
