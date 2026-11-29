class Solution {
    public int countValidStrings(int n, int k) {
        // int temp=n-k;
        // int x1=(int) Math.pow(26,k);
        // int x2=(int) Math.pow(25,temp);
        // return x1*x2;
        long MOD=1_000_000_007L;
        long ans=1;
        for(int i=0;i<k;i++)  ans=(ans*26)%MOD;
        for(int i=0;i<n-k;i++) ans=(ans*25)%MOD;
        return (int)ans;
    }
}
