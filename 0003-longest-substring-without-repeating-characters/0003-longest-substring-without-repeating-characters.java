class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] arr = s.toCharArray();
        int left=0 , right = 0 , max = 0;
        while(right<arr.length){
            for(int i=left; i<right;i++){
                if(arr[i]==arr[right]){
                    left=i+1;
                    break;
                }
            }
            int last=right-left+1;
            max=Math.max(max,last);
            right++;
        }
        return max;
    }
}