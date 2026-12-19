class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String s1="";
        for(String i:words)
        {
             s1+=i;
             if(s1.equals(s))
             {
                return true;
             }
             if(s1.length()>s.length())
             {
                return false;
             }
        }
        return false;
    }
}