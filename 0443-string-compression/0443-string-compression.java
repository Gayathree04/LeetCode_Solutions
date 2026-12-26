class Solution {
    public int compress(char[] chars) {
        int i=0,j=0,n=chars.length;
        while(j<n){
            char curr=chars[j];
            int count=0;
            while(j<n && chars[j]==curr){
                j++;
                count++;
            }
            chars[i++]=curr;
            if(count>1){
                String s= Integer.toString(count);
                for(char c:s.toCharArray()){
                    chars[i++]=c;
                }
            }
        }
        return i;
    }
}