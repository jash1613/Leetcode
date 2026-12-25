class Solution {
    public String minWindow(String s, String t) {
        
        HashMap<Character,Integer> h1=new HashMap<>();
        for(int i=0;i<t.length();i++)
        {
            h1.put(t.charAt(i),h1.getOrDefault(t.charAt(i),0)+1);
        }
        int l=0;
        String ans="";
        int minl=Integer.MAX_VALUE;
         HashMap<Character,Integer> h2=new HashMap<>();
        int r=0;
        while(r<s.length())
        {
            if(h1.containsKey(s.charAt(r)))
            {

            
            h2.put(s.charAt(r),h2.getOrDefault(s.charAt(r),0)+1);
            }
           while(solve(h1,h2))
            {
                if(r-l+1<minl)
                {
                    minl=r-l+1;
                    ans = s.substring(l, r + 1);
                    
                }
                if(h1.containsKey(s.charAt(l)))
                {
                    h2.put(s.charAt(l),h2.get(s.charAt(l))-1);
                }              
              l++;
            }
            
            r++;
                      
         }
                
                
        
        return ans;
    }
        
    
    public boolean solve(HashMap<Character,Integer> h1,HashMap<Character,Integer> h2)
    {
           
       
            for(char ch: h1.keySet())
            { 
                if(h2.getOrDefault(ch,0)<h1.get(ch))
                {
                    return false;
                }
            }
            return true;
    }
}
