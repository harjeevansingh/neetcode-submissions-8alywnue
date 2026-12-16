class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length()];

        for(int i=s.length()-1;i>=0;i--){
            for(String word: wordDict){
                if(s.substring(i).startsWith(word)
                    && (i + word.length() == s.length()
                    || (
                        i + word.length() < s.length()
                        && dp[i+word.length()] 
                    ))){
                        System.out.println("i = " + i + ", wordToCheck - " +s.substring(i) + ", word = " + word + ", isMatch - " + s.substring(i).startsWith(word) + ", dp[i] = " + ((i+word.length()) < s.length() ? dp[i+word.length()] : "null"));
                        dp[i] = true;
                        break;
                }
            }
        }

        return dp[0];
        
    }
}
