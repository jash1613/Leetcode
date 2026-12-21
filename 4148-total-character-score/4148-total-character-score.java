class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] f=new int[256];
        int s=0;
        for(int i=0;i<word.length();i++)
        {
            f[word.charAt(i)]++;
        }
        for(int i=0;i<chars.length();i++)
        {
            if(f[chars.charAt(i)]>limits[i])
            {
                s=s+limits[i];
                f[chars.charAt(i)]=0;
            }
            else if(f[chars.charAt(i)]==limits[i])
            {
                s=s+f[chars.charAt(i)];
                f[chars.charAt(i)]=0;
            }
            else
            {
                s=s+f[chars.charAt(i)];
            }
        }
        return s;
    }
}