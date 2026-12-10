class Solution {
    public int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;

        int currentMax = 1;
        int currentMin = 1;

        for(int n: nums){
            int temp = n*currentMax;
            currentMax = Math.max(Math.max(n*currentMax, n*currentMin), n);
            currentMin = Math.min(Math.min(temp, n*currentMin), n);
            max = Math.max(currentMax, max);
        }

        return max;
    }
}
