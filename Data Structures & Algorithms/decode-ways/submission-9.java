class Solution {
    public int dfs(String s, int i, int[] dp){

        if(i == s.length()){
            return 1;
        }

        if(s.charAt(i) == '0'){
            return 0;
        }

        int res = dp[i];

        if(res != -1){
            return res;
        }

        
        int res1 = dfs(s, i+1, dp);
        int res2 = 0;

        if(i<s.length()-1){
        int num = (s.charAt(i) - '0') * 10 + (s.charAt(i+1) - '0');

        if( num <=26){
            res2 = dfs(s, i+2, dp);
        }
        }

        res = res1+res2;
        dp[i] = res;
        return res;
    }
    public int numDecodings(String s) {
        int[] dp = new int[s.length()];
        Arrays.fill(dp, -1);
        return dfs(s, 0, dp);
    }
}
