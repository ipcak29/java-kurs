public class Main {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 1};
        int[] nums2 = new int[]{2, 7, 9, 3, 1};

        Solution solution = new Solution();

        System.out.println("Najwieksza kwota do zrabowania bez policji: " + solution.rob(nums));
        System.out.println("Najwieksza kwota do zrabowania bez policji: " + solution.rob(nums2));
    }
}
