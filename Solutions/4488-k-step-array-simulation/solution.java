class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] New=nums.clone();
        while(k!=0)
        {
            for(int i=0;i<nums.length;i++){
             if(i>0&&(nums[i]>nums[i-1]))  New[i]=New[i]+1;
             if(i<nums.length-1&&(nums[i]<=nums[i+1])) New[i]=New[i]-1;
            }
            nums=New.clone();
            k--;
        }
        return New;
    }
}
