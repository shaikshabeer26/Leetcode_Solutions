class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
      if(t==0) return x;
      if(x>=70)
      {
          x+=t/slowRate;
          return Math.min(100,x);
      }
     if(x<70)
     {
         int temp=t/fastRate;
         if((x+temp)<=70) return x+=temp;
         else{
             int z=70-x;
             x+=z;
             t-=z*fastRate;
             if(t<slowRate) return x;
             else
             {
                  x+=t/slowRate;
               return Math.min(100,x) ;
             } }   }
      return 0; 
    }
}
