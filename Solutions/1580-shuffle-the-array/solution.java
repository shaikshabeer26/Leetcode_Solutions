class Solution {
    public int[] shuffle(int[] nums, int n) {
        int ans[]=new int[nums.length];
        int idx1=0,idx2=1;
        for(int i=0,j=n;i<n&&j<nums.length;i++,j++)
        {
           ans[idx1]=nums[i];
           ans[idx2]=nums[j];
           idx1+=2;
           idx2+=2;
        }
        return ans;
    }
}
