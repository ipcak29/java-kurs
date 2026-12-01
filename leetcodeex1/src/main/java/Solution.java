public class Solution {
    public static void main(String[] args) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        int[] nums = new int[]{
                2, 3, 1, 1, 4
        };

        for (int i = 0; i < nums.length - 1; i++) {
            int reach = i + nums[i];

            if (reach > farthest) {
                farthest = reach;
            }

            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        System.out.println(jumps);
    }
}