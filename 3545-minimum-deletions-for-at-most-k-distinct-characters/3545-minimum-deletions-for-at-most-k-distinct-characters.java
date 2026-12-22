class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> h1=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            h1.put(s.charAt(i),h1.getOrDefault(s.charAt(i),0)+1);
        }
        if(h1.size()<=k)
        {
            return 0;
        }
        ArrayList<Integer> a1=new ArrayList<>();
        for(int i: h1.values())
        {
            a1.add(i);
        }
        Collections.sort(a1);
        int sum=0;
        for(int i=0;i<h1.size()-k;i++)
        {
            sum+=a1.get(i);

        }
        return sum;

    }
}