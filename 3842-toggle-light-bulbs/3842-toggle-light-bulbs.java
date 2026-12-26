class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> arr=new ArrayList<>();
        Map<Integer,Integer> mp=new HashMap<>();
        for(int n:bulbs)
            {
                mp.put(n,mp.getOrDefault(n,0)+1);
            }
        for(Map.Entry<Integer,Integer> entry:mp.entrySet())
            {
            if(entry.getValue()%2!=0)
            {
                arr.add(entry.getKey());
            }
            }      
        Collections.sort(arr);
               
        return arr;
        
        
    }
}