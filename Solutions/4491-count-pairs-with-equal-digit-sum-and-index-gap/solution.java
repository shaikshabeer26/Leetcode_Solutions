class Solution {
    public long countPairs(int[] nums, int d) {
      int len=nums.length;
      long valid=0;
      int digsum[]=new int[len];
      int i=0;
      for(int temp:nums){
          int sum=0;
          while(temp>0){
              int x=temp%10;
              sum+=x;
              temp=temp/10;
          }
          digsum[i++]=sum;
      }
      // for(int k=0;k<len-1;k++)
      // {
      //     for(int j=k+1;j<len;j++)
      //     {
      //         if((j-k)>=d &&digsum[k]==digsum[j]) valid++;  
      //     }
      // }
        int[] freq=new int[100];
        for(int j=d;j<len;j++){
            freq[digsum[j-d]]++;
            valid+=freq[digsum[j]];
        }
        return valid;
    }
}
