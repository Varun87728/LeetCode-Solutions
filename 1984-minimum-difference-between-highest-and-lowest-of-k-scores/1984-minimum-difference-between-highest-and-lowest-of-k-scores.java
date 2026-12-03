class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int left=0;
        int right=k-1;
        int min=Integer.MAX_VALUE;
        while(right<nums.length){
            int diff=nums[right]-nums[left];
            min=Math.min(min,diff);
            left++;
            right++;
        }
        return min;
    }
}