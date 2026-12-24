class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        List<Integer> l1=new ArrayList<>();
        int []dp=new int[nums.length];
        int []p=new int[nums.length];
        Arrays.fill(dp,1);
        Arrays.fill(p,-1);
        Arrays.sort(nums);
        for(int i=1;i<nums.length;i++)
        {
             for(int j=0;j<i;j++)
             {
                if(nums[i]%nums[j]==0 && dp[j]+1>dp[i])
                {
                    dp[i]=dp[j]+1;
                    p[i]=j;
                }
             }
        }
       int l = 0;
       for(int i = 1; i < nums.length; i++)
        {
             if(dp[i] > dp[l])
            {
                 l = i;
            }
        }
        while(l!=-1)
        {
            l1.add(nums[l]);
            l=p[l];
        }
        Collections.reverse(l1);
        return l1;
    }
}