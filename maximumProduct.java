//628
class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        //3 largest no
        int result1 = nums[n-1] * nums[n-2] * nums[n-3];

        //2 small + 1 large
        int result2 = nums[0] * nums[1] * nums[n-1];

        return Math.max(result1, result2);
    }
}
