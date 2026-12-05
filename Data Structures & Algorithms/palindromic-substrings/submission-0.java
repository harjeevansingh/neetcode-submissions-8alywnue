class Solution {
    public int countSubstrings(String s) {
        int len = s.length();
        int totalCount = 0;

        for(int i=0;i<len;i++){
            // for odd count
            int l = i;
            int r = i;

            // int currentCount = 0;

            while(l<=r && l>=0 && r<len && s.charAt(l) == s.charAt(r)){
                // currentCount++;
                totalCount++;
                l--;
                r++;
            }


            // even count
            l=i;
            r=i+1;

            while(l<=r && l>=0 && r<len && s.charAt(l) == s.charAt(r)){
                // currentCount++;
                totalCount++;
                l--;
                r++;
            }
        }

        return totalCount;
    }
}
