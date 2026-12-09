class Solution {

    public int helper(int[] coins, int i, int amount, int[][] dp){
        // System.out.println("index - " + i + ", amount - " + amount);
       
              if( amount ==0 ){
            return 0;
        }
        if(i>=coins.length || coins[i]>amount){
            return -1;
        }

 

        int res = dp[i][amount];
        if(res != -2){
            return res;
        }

        int res1 = helper(coins, i, amount-coins[i], dp);
        int res2 = helper(coins, i+1, amount-coins[i], dp);
        int res3 = helper(coins, i+1, amount, dp);

        // System.out.println("res1 - " + res1 + ", res2 - " + res2 + ", res3 - " + res3);


        int min = Integer.MAX_VALUE;

        if (res1 != -1) min = Math.min(min, res1+1);
        if (res2 != -1) min = Math.min(min, res2+1);
        if (res3 != -1) min = Math.min(min, res3);

        res = min == Integer.MAX_VALUE || min == -1 ? -1 : min;
        dp[i][amount] = res;

        return res;
    }

    public int coinChange(int[] coins, int amount) {
        if(amount == 0){
            return 0;
        }
        if(coins[0] == amount){
            return 1;
        }

        Arrays.sort(coins);

        int[][] dp = new int[coins.length][amount+1];
        for(int i=0;i<coins.length;i++){
            Arrays.fill(dp[i], -2);
        }

        return helper(coins, 0, amount, dp);

        
    }
}
