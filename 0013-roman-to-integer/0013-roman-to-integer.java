class Solution {
    public int romanToInt(String s) {
         int sum=0;
         int i=0;
         while(i<s.length())
         {
              if(s.charAt(i)=='M')
              {
                sum+=1000;
                i=i+1;
              }
              else if(s.charAt(i)=='D')
              {
                sum+=500;
                i=i+1;
              }
              else if(s.charAt(i)=='C')
              {
                   if(i+1<s.length() && s.charAt(i+1)=='D')
                   {
                     sum+=400;
                     i=i+2;
                   }
                   else if(i+1<s.length() && s.charAt(i+1)=='M')
                   {
                    sum+=900;
                    i=i+2;
                   }
                   else
                   {
                    sum+=100;
                    i=i+1;
                   }
              }
              else if(s.charAt(i)=='L')
              {
                 sum+=50;
                 i=i+1;
              }
              else if(s.charAt(i)=='X')
              {
                 if(i+1<s.length() && s.charAt(i+1)=='L')
                 {
                    sum+=40;
                    i=i+2;
                 }
                  else if(i+1<s.length() && s.charAt(i+1)=='C')
                 {
                    sum+=90;
                    i=i+2;
                 }
                 else
                 {
                     sum+=10;
                     i=i+1;
                 }
              }
              else if(s.charAt(i)=='V')
              {
                sum+=5;
                i=i+1;
              }
              else if(s.charAt(i)=='I')
              {
                 if(i+1<s.length() && s.charAt(i+1)=='V')
                 {
                     sum+=4;
                     i=i+2;
                 }
                 else if(i+1<s.length() && s.charAt(i+1)=='X')
                 {
                    sum+=9;
                    i=i+2;
                 }
                 else
                 {
                    sum+=1;
                    i=i+1;
                 }
              }

         }
         return sum;
    }
}