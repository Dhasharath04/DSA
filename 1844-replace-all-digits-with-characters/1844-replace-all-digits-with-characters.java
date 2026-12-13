class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++)
        {
            if(i%2==0)
            {
                sb.append(s.charAt(i));
            }
            else
            {
                int d=s.charAt(i)-'0';
                char ch=(char)(s.charAt(i-1)+d);
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}