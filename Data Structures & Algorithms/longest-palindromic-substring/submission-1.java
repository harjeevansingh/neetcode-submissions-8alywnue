class Solution {
    public String longestPalindrome(String s) {
        int len = s.length();
        int maxLen = 0;
        int maxL = 0;
        int maxR = 0;

        for(int i=0;i<len;i++){
            // odd length
            int l = i;
            int r = i;

            while(l>=0 && r<len && s.charAt(l) == s.charAt(r)){
                if(r-l+1 > maxLen){
                    maxL = l;
                    maxR = r;
                    maxLen = r-l+1;
                }
                l--;
                r++;
            }

            // even length
            l = i;
            r = i+1;

            while(l>=0 && r<len && s.charAt(l) == s.charAt(r)){
                if(r-l+1 > maxLen){
                    maxL = l;
                    maxR = r;
                    maxLen = r-l+1;
                }
                l--;
                r++;
            }
        }

        return s.substring(maxL, maxR+1);
    }
}
