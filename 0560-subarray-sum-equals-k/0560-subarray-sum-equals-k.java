class Solution {
    public int subarraySum(int[] nums,int k) {
        for(int i=1;i<nums.length;i++){
            nums[i]=nums[i-1]+nums[i];
        }
        int count = 0;
        for(int start=0;start<nums.length;start++){
            int sum = 0;
            for(int end=start;end<nums.length;end++){
                if(start==0){
                    sum=nums[end];
                }
                else{
                    sum=nums[end]-nums[start-1];
                }
                if (sum==k){
                    count ++;
                }
            }
        }
        return count;
    }
}