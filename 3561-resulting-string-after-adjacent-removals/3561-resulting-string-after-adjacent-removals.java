class Solution {
    public String resultingString(String s) {
        int n=s.length();
        StringBuilder str=new StringBuilder();
        for(int i=0;i<n;i++)
        {
            char c=s.charAt(i);
            if(str.length()>0)
            {
                char c1=str.charAt(str.length()-1);
                int m=Math.abs(c-c1);
                if(m==1|| m==25)
                {
                    str.deleteCharAt(str.length()-1);
                    continue;
                }
            }
            str.append(c);
        }
        return str.toString();
        
    }
}