class Solution {
    public int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;

        int currentMax = 1;
        int currentMin = 1;

        for(int n: nums){
            int temp = n*currentMax;
            currentMax = Math.max(n ,Math.max(n*currentMax, n*currentMin));
            currentMin = Math.min(n, Math.min(temp, n*currentMin));
            max = Math.max(currentMax, max);
        }

        return max;
    }
}
