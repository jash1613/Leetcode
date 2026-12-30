class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> h1=new HashMap<>();
        for(String i:arr)
        {
            h1.put(i,h1.getOrDefault(i,0)+1);
        }
        for(String i: arr)
        {
            if(h1.get(i)==1)
            {
                k--;
                if(k==0)
                {
                    return i;
                }
            }
        }
        return "";
    }
}