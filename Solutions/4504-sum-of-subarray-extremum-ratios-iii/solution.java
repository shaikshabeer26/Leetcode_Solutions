class Solution {
    public long extremumRatioSum(int[] nums) {
        int len=nums.length;
        long res=0;
        long count=1;
        // for(int i=0;i<len;i++)
        // {
        //    int max_val=nums[i];
        //    int min_val=nums[i];
        //    for(int j=i;j<len;j++)
        //    {
        //        max_val=Math.max(nums[j],max_val);
        //        min_val=Math.min(nums[j],min_val);
        //        res+=min_val/max_val;
        //    } 
        // }
        for(int i=1;i<len;i++)
        {
            if(nums[i]==nums[i-1]) count++;
            else {
                res+=count*(count+1)/2;
                count=1;
            }
        }
        res+=count*(count+1)/2;
        return res;
    }
}
