class Solution {
    public boolean dfs(String s, List<String> wordDict, int index, Boolean[] dp){
        if(index == s.length()){ // 6 != 10 // 9 != 10
            return true;
        }
        Boolean dpp = dp[index];
        if(dpp != null){
            return dpp;
        }
        boolean isMatch = false;
        for(String word: wordDict){ // car // sin
            int wordLen = word.length(); // 3 // 3
            if(s.startsWith(word, index) // c == c -> true // s == s-> true
                && dfs(s, wordDict, index+wordLen, dp)){ // 9
                isMatch = true;
                break;
            }
        }
        dp[index] = isMatch;
        return isMatch;
    }
    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean[] dp = new Boolean[s.length()];
        return dfs(s, wordDict, 0, dp);
    }
}
