class Solution {
    public int[] getConcatenation(int[] nums) {
        int len=nums.length;
        int ans[]=new int[2*len];
        // ans=nums.clone();
        // for(int i=len,j=0;i<2*len && j<len;i++,j++){
        //     ans[i]=nums[j];
        // }
        int j=0;
        for(int i=0;i<2*len;i++)
        {
           ans[i]=nums[j++];
           if(j==len) j=0;
        }
        return ans;
    }
}
