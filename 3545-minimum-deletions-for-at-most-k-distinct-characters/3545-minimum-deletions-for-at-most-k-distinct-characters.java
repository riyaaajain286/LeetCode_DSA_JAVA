class Solution {
    public int minDeletion(String s, int k) {
       HashMap<Character, Integer> map=new HashMap<>();
         // Step 1: Count frequency of each character
       for(char ch:s.toCharArray()){
        map.put(ch,map.getOrDefault(ch,0)+1);
       }
        // Step 2: If distinct characters <= k
       if(map.size()<=k) return 0;
       // Step 3: Store frequencies in a list
       ArrayList<Integer> list=new ArrayList<>(map.values());
       // Step 4: Sort frequencies in ascending order
       Collections.sort(list);
      
       // Step 5: Remove least frequent characters
       int remove=map.size()-k;
       int ans=0;

       for(int i=0;i<remove;i++){
           ans+=list.get(i);
       }
       return ans;
    }
}