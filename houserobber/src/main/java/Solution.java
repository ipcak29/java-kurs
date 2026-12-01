class Solution {
    public int rob(int[] nums) {

        int bestIfRobbed = 0;
        int bestIfNotRobbed = 0;
//        0{5, 1, 1, 5};

        for (int amount : nums) {
            int newBestIfRobbed = bestIfNotRobbed + amount;
            int newBestIfNotRobbed = Math.max(bestIfRobbed, bestIfNotRobbed);

            bestIfRobbed = newBestIfRobbed;
            bestIfNotRobbed = newBestIfNotRobbed;
        }
        return Math.max(bestIfRobbed, bestIfNotRobbed);
    }
}