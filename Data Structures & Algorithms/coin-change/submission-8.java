class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        Arrays.fill(dp, amount+1);
        dp[0] = 0;

        for(int currentAmount=1;currentAmount<amount+1;currentAmount++){
            for(int coin: coins){
                if(currentAmount<coin){
                    continue;
                }
                dp[currentAmount] = Math.min(dp[currentAmount], 1 + dp[currentAmount-coin]);
            }
        }

        return dp[amount] <= amount ? dp[amount] : -1;
    }
}
