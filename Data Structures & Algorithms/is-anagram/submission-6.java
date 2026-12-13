class Solution {
    public boolean isAnagram(String s, String t) {
         if(s.length()!=t.length()){
            return false;
        }
      int freq[]=new int[26];
        int len=s.length();
        for(int i=0;i<len;i++){
            char ch=s.charAt(i);
            int index=ch-'a';
            freq[index]++;
        }

        for(int i=0;i<len;i++){
            char ch=t.charAt(i);
            int index=ch-'a';
            if(freq[index]==0){
                return false;
            }
            freq[index]--;
        }
        return true;
    }
}
