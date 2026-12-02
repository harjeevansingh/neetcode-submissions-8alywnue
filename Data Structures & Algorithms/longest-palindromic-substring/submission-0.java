class Solution {
    public String longestPalindrome(String s) {
        int len = s.length();
        int maxLen = 0;
        int maxStart = 0;
        int maxEnd = 0;
        for(int i=0;i<len;i++){
            for(int j=i;j<len;j++){
                int end = j;
                int start = i;
                boolean isPalindrome = true;
                while(start<=end){
                    if(s.charAt(start) != s.charAt(end)){
                        isPalindrome = false;
                        break;
                    }
                    end--;
                    start++;
                }
                if(isPalindrome && j-i+1 > maxLen){
                    maxLen = j-i+1;
                    maxStart = i;
                    maxEnd = j;
                }
            }
        }
        return s.substring(maxStart, maxEnd+1);
        
    }
}
