class Solution {
    public double extremumRatioSum(int[] nums) {
        int len=nums.length;
        double sum=len;
       // Arrays.sort(nums);
        for(int i=0;i<len;i++){ 
            int maxval=nums[i];
            int minval=nums[i];
            for(int j=i+1;j<len;j++)
            {
               maxval=Math.max(maxval,nums[j]);
               minval=Math.min(minval,nums[j]);
               sum+= (double) maxval/minval;
            } }
        return sum;
    }
}
