public class Leetcode27 {
    public static int removeElement(int[] nums, int val) {
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }

    static void main() {
        int[] nums = new int[]{3, 2, 2, 3};
        int val = 3;

        System.out.println(removeElement(nums, val));
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}
