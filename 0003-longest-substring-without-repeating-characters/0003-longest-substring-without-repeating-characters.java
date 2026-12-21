class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int i=0;
        int n=s.length();
        int maxLen=0;
        for(int j=0;j<n;j++){
            char ch=s.charAt(j);
            while(set.contains(ch)){
                set.remove(s.charAt(i));
                i++;
            }
            set.add(ch);
            maxLen=Math.max(j-i+1,maxLen);
        }
        return maxLen;
    }
}