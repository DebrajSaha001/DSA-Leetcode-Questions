class Solution {
    public int maxProduct(int[] nums) {
        int maxProducts = nums[0];
        int minProducts = nums[0];
        int ans = nums[0];

        for(int i = 1; i < nums.length; i++) {
            int curr = nums[i];

            int tempMax = Math.max(curr, Math.max(maxProducts * curr, minProducts * curr));
            int tempMin = Math.min(curr, Math.min(maxProducts * curr, minProducts * curr));

            maxProducts = tempMax;
            minProducts = tempMin;

            ans = Math.max(ans, maxProducts);
        }

        return ans;
    }
}
