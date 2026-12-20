class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(Character.isLetterOrDigit(ch))
               sb.append(ch);
        }
        String newString=sb.toString();
         int n=newString.length();
        int i=0,j=n-1;
        while(i<j){
            if(newString.charAt(i)!=newString.charAt(j)){
               return false;
            }
            i++;
            j--;
        }
        return true;
    }
}