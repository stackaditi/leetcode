class Solution {
    public boolean halvesAreAlike(String s) {
        int mid = s.length()/2;
        String vowels = "aeiouAEIOU";

        int count1 = 0;
        int count2 = 0;
        for(int i=0;i<mid;++i){
            char ch = s.charAt(i);
            if(vowels.indexOf(ch)!=-1){
                count1++;
            }
        }
        for(int i=mid;i<s.length();++i){
            char ch = s.charAt(i);
            if(vowels.indexOf(ch)!=-1){
                count2++;
            }
        }
          return count1 == count2;
    }
}