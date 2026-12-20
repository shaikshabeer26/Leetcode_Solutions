class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
       int w_len=word.length();
       int c_len=chars.length();
        int score=0;
        for(int i=0;i<c_len;i++)
        {
            int temp=0;
            for(int j=0;j<w_len;j++)
            {
             if(chars.charAt(i)==word.charAt(j)) temp++;
            }
            if(temp>=limits[i]) score+=limits[i];
            else score+=temp;
        }
        return score;
    }
}
