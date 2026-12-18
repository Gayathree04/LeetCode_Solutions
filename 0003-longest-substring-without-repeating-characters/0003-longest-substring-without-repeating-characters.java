class Solution {
    public int lengthOfLongestSubstring(String s) {
        int freq[]=new int [256];
        int left=0;
        int maxlen=0;
        for(int right=0;right<s.length();right++){
            char c1=s.charAt(right);
            freq[c1]++;
            while(freq[c1]>1){
                char c2=s.charAt(left);
                freq[c2]--;
                left++;
            }
            maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}