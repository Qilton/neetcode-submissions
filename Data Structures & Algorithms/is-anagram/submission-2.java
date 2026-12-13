class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer> index1= new HashMap<>();
        HashMap<Character,Integer> index2= new HashMap<>();

        for(int i=0;i<s.length();i++){
            index1.put(s.charAt(i),index1.getOrDefault(s.charAt(i),0)+1);
            index2.put(t.charAt(i),index2.getOrDefault(t.charAt(i),0)+1);
        }
       
        if(index1.equals(index2)){
            return true;
        }
        return false;
    }
}
