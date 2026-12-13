class Solution {
    public int[] findErrorNums(int[] nums) {
        int res[]=new int[2];
        // for(int i=0;i<nums.length-1;i++)
        // {
        //     if(nums[i]==nums[i+1]){
        //         res[0]=nums[i];
        //         if((res[0]+1)<=nums.length) res[1]=res[0]+1;
        //         else res[1]=res[0]-1;
        //         return res;
        //     }
        // }
        //-->1.convert into strings and check which number is missing b/w the 1 to n using the contains or not
        //-->2.sort the array and check which number is missing 
         Arrays.sort(nums);
         int num=1;
        // for(int i=0;i<nums.length;i++)
        // {
        //     if(nums[i]==num) num++;
        //     else{
        //         //if(nums[i]==nums[i+1]) res[i]=nums[i]
        //         res[1]=num;
        //         if(i==0) res[0]=nums[i];
        //         else res[0]=num-1;     
        //     }
        // }
         for (int i = 0; i < nums.length; i++) {
            if (nums[i] == num) {
                num++;
            } else if (nums[i] < num) {
                // nums[i] is a duplicate (it equals num - 1)
                // Do NOT increment num; let the next element catch up
                res[0] = nums[i];
            } else {
                // nums[i] > num, which means 'num' was skipped (missing)
                res[1] = num;
                // Advance num past the missing number and current nums[i]
                num = nums[i] + 1;
            }
        }

        // If the missing number was never found in the loop, it must be n
        // Example: [1, 2, 2] -> loop finishes with res[1] = 0 and num = 3
        if (res[1] == 0) {
            res[1] = num;
        }
        //-->3.hashmap
        return res;
    }
}
