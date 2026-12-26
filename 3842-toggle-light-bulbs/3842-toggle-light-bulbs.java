class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> a1=new ArrayList<>();
      HashMap<Integer,Integer> h1=new HashMap<>();
      for(int i:bulbs)
      {
        h1.put(i,h1.getOrDefault(i,0)+1);
      }  
      for(int i:h1.keySet())
      {
           if(h1.get(i)%2!=0)
           {
             a1.add(i);
           }
      }
      Collections.sort(a1);
      return a1;
    }
}