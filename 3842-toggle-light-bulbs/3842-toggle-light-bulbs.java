class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
     int[] arr=new int[101];
     ArrayList<Integer> arr1=new ArrayList<>();
     for(int d:bulbs)
     {
        arr[d]++;
     }
     for(int i=0;i<101;i++)
     {
        if(arr[i]%2!=0)
        {
           arr1.add(i);
        }
     }
     return arr1;
        
    }
}