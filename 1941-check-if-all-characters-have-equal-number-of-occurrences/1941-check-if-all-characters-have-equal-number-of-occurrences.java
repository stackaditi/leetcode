class Solution {
    public boolean areOccurrencesEqual(String s) {
        int[] freq = new int[26];
        for(int i=0;i<s.length();++i){
            freq[s.charAt(i)-'a']++;
        }
        int excepted = 0;
        for(int i = 0; i < 26; i++) {
         if(freq[i] == 0) {
        continue;
    }
      if(excepted==0){
        excepted = freq[i];
      }
      if(freq[i]!=excepted){
        return false;
      }
}
   return true;
    
    }
}