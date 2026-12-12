class Solution {
    public long maxProduct(int[] nums) {
        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;

        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;

        for (int num : nums) {
            // Two smallest elements
            if (num < min1) {
                min2 = min1;
                min1 = num;
            }
            
            else if (num < min2)
                min2 = num;

            // Two largest elements
            if (num > max1) {
                max2 = max1;
                max1 = num;
            }
            
            else if (num > max2)
                max2 = num;
        }

        long k = 100000L;

        long option1 = k * min1 * min2;
        long option2 = -k * min1 * max1;
        long option3 = k * max1 * max2;
        long option4 = -k * min1 * max1;

        return Math.max(Math.max(option1, option2), Math.max(option3, option4));
    }
}