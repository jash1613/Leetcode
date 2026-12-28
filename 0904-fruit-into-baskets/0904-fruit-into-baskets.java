class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer,Integer> h1=new HashMap<>();
        int l=0;
        int r=0;
        int maxs=0;
        for(int i=r;i<fruits.length;i++)
        {
             h1.put(fruits[i],h1.getOrDefault(fruits[i],0)+1);
            while(h1.size()>2)
             {
                h1.put(fruits[l],h1.get(fruits[l])-1);
                if(h1.get(fruits[l])==0)
                {
                h1.remove(fruits[l]);
                }
                    l++;
             }
         
             
            
             maxs=Math.max(maxs,i-l+1);
            
        }
        return maxs;
    }
}