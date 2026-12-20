class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int leftMax=height[0];
        int rightMax=height[n-1];
        int left=1;
        int right=n-2;
        int ans=0;
        while(left<=right){
            if(leftMax<=rightMax){
                if(height[left]>=leftMax){
                    leftMax=height[left];
                }else{
                    ans+=leftMax-height[left];
                }
                left++;
            }else{
                if(height[right]>=rightMax){
                    rightMax=height[right];
                }else{
                    ans+=rightMax-height[right];
                }
                right--;
            }
        }
        return ans;
    }
}