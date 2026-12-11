public class Leetcode3946 {
    public static int maximumSaleItems(int[][] items, int budget) {
        
        return 1;
    }

    static void main() {
        int[][] items = new int[][]{{6, 2}, {2, 6}, {3, 4}};
        int budget = 9;

        System.out.println(maximumSaleItems(items, budget));

        for (int i = 0; i < 3 ; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.println(items[i][j]);
            }
        }
    }
}
