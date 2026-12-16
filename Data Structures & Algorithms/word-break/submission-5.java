class Solution {
    public boolean dfs(String s, List<String> wordDict, int index, int[] dp){
        if(index == s.length()){ // 6 != 10 // 9 != 10
            return true;
        }
        int dpp = dp[index];
        if(dpp != -1){
            return dpp == 1;
        }
        boolean isMatch = false;
        for(String word: wordDict){ // car // sin
            int wordLen = word.length(); // 3 // 3
            if(s.startsWith(word, index) // c == c -> true // s == s-> true
                && index + wordLen <= s.length() // 6 + 3 = 9 <10 // 9+3==12 !<= 10
                && dfs(s, wordDict, index+wordLen, dp)){ // 9
                isMatch = true;
                break;
            }
        }
        dp[index] = isMatch ? 1 : 0;
        return isMatch;
    }
    public boolean wordBreak(String s, List<String> wordDict) {
        int[] dp = new int[s.length()];
        Arrays.fill(dp, -1);
        return dfs(s, wordDict, 0, dp);
    }
}
