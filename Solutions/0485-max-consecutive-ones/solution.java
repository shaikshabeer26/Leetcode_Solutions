class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int len=nums.length;
        int max=0,tmax=0;
        // for(int temp:nums){
        //     if(temp==1) tmax++;
        //     else{
        //         if(max<tmax) max=tmax;
        //         tmax=0;
        //     }
        // }
        for(int i=0;i<nums.length;i++)
        {
          if(nums[i]==1) tmax=tmax+1;
          else{
            if(max<tmax) max=tmax;
            tmax=0;
          }
          if(max<tmax) max=tmax;
        }
        return max;
    }
}
