class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer>ans=new ArrayList<>();
        int n=nums.length;
        int majority=n/3;
        for(int i=0;i<n;i++){
            if(ans.contains(nums[i])){
                continue;
            }
            int count=0;
            for(int j=0;j<n;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count>majority){
                ans.add(nums[i]);
            }
        }
        return ans;
    }
}