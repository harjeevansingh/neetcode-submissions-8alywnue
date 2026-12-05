class Solution {
    public int dfs(String s, int i, int[] dp){

        if(i == s.length()){
            return 1;
        }

        if(i>s.length() || s.charAt(i) == '0'){
            return 0;
        }

        int res = dp[i];

        if(res != -1){
            return res;
        }

        
        int res1 = dfs(s, i+1, dp);
        int res2 = 0;

        if(i<s.length()-1 && Integer.parseInt(s.substring(i, i+2)) <=26){
            res2 = dfs(s, i+2, dp);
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
