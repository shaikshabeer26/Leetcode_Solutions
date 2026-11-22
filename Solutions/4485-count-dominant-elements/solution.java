class Solution {
    public int countDominantElements(int[] nums) {
        int len=nums.length;
        if(len==1) return 1;
        int count=0;
        if(nums[0]>=nums[1]) count++;
        if(nums[len-1]>=nums[len-2]) count++;
        int temp=0;
        for(int i=1;i<len-1;i++)
        {
           temp=(nums[i-1]+nums[i+1]);
           if(2*nums[i]>=temp) count++;
        }
        return count;
    }
}
