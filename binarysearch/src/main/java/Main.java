public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] nums = new int[]{1, 3, 5, 6};

        System.out.println(solution.searchInsert(nums, 5));
        System.out.println(solution.searchInsert(nums, 2));
        System.out.println(solution.searchInsert(nums, 7));
    }
}
