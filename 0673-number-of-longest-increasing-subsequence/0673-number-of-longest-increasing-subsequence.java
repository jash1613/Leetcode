class Solution {
    public int findNumberOfLIS(int[] nums) {
        int []dp=new int[nums.length];
        int []c=new int[nums.length];
        Arrays.fill(dp,1);
        Arrays.fill(c,1);
        dp[0]=1;
        int maxc=1;
        for(int i=1;i<nums.length;i++)
        {
            for(int j=0;j<i;j++)
            {
               if(nums[j]<nums[i])
               {
                     if(dp[j]+1>dp[i])
                     {
                        dp[i]=dp[j]+1;
                        c[i]=c[j];
                     }
                     else if(dp[j]+1==dp[i])
                     {
                        c[i]+=c[j];
                     }
               }
            }
            maxc=Math.max(maxc,dp[i]);
        }
        int r = 0;

        for (int i = 0; i < nums.length; i++) {
            if (dp[i] == maxc) {
                r += c[i];
            }
        }

        return r;
      
       
    }
}