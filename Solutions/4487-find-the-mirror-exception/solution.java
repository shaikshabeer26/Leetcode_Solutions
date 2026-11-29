class Solution {
    public int findMirrorException(int[] nums) {
        // int len=nums.length;
        // if(len==1) return -1;
        //ArrayList<Integer> list1=new ArrayList();
        Set<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        for(int num:set)
        {
        int temp=num,rev=0;
        while(temp>0)
        {
          int x=temp%10;
          rev=rev*10+x;
          temp=temp/10;
        }
        if(!set.contains(rev)) return num;
        }
        return -1;
    }
}
