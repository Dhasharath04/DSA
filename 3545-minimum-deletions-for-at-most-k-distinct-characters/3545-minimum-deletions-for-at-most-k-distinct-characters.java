class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        ArrayList<Integer> arr=new ArrayList<>();
        HashMap<Character,Integer> h1=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            h1.put(ch,h1.getOrDefault(ch,0)+1);
        }
        for(int d:h1.values())
        {
            arr.add(d);
        }
        int i=0;
       int[] arr1=new int[arr.size()];
       for(int d1:arr)
       {
        arr1[i++]=d1;
       }
      Arrays.sort(arr1);
      int n1=arr1.length;
      int s1=0;
     
      for(int j=0;j<n1-k;j++)
      {
        s1+=arr1[j];
      }
        return s1;
    }
}