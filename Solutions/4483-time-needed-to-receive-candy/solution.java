class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time=0;
        numChildren++;
          while(numChildren>0){
           int tempadults=Math.min(4,numAdults);
            numAdults-=tempadults;
            int tempchild=8+(4-tempadults);
            numChildren-=tempchild;
           if(numChildren<=0) return time;
            time+=5;
    
          }
        return time;
        
    }
}
