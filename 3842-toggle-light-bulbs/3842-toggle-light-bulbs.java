class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map=new HashMap<>();
        List<Integer> list=new ArrayList<>();
        int n=bulbs.size();
        for(int i=0;i<n;i++){
            map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0)+1);
        }
        for(int key:map.keySet()){
            if(map.get(key)%2==1){
                list.add(key);
            }
        }
        Collections.sort(list);
        return list;
    }
}