class Solution {
    public boolean isAnagram(String s, String t) {
          if (s.length() != t.length()) {
            return false;
        }
        for(int i=0;i<s.length();i++){
            int c=s.charAt(i);
            for(int j=0;j<t.length();j++){
                int ch=t.charAt(j);
                if(c!=ch){
                    return false;
                }
            }
        }
        return true;
    }
}
