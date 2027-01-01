class Solution {
    public int maxProduct(int[] nums) {
        int max = nums[0];
        int maxProd = nums[0];   // max product of subarray ending at i
        int minProd = nums[0];   // min product of subarray ending at i

        for (int i = 1; i < nums.length; i++) {
            int cur = nums[i];
            int newMax = Math.max(cur, Math.max(cur * maxProd, cur * minProd));
            int newMin = Math.min(cur, Math.min(cur * maxProd, cur * minProd));
            maxProd = newMax;
            minProd = newMin;
            max = Math.max(max, maxProd);
        }
        return max;
    }
}