class Solution {
    public int maxProduct(int[] nums) {
        int max = Arrays.stream(nums).max().getAsInt();

        int currentMax = 1;
        int currentMin = 1;

        for(int n: nums){
            int temp = n*currentMax;
            currentMax = Collections.max(Arrays.asList(n*currentMax, n*currentMin, n));
            currentMin = Collections.min(Arrays.asList(temp, n*currentMin, n));
            max = Collections.max(Arrays.asList(currentMax, max));
        }

        return max;
    }
}
