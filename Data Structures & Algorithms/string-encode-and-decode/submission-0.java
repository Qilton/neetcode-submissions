class Solution {

    public String encode(List<String> strs) {
  int n=strs.size();
        String encoded="";
        for(int i=0;i<n;i++){
            String s=strs.get(i);
            int l=s.length();

            encoded+=l+"%"+s;
        }
        return encoded;
    }

    public List<String> decode(String str) {
List<String> strs=new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '%') j++;
            int l = Integer.parseInt(str.substring(i, j));
            strs.add(str.substring(j + 1, j + 1 + l));
            i = j + 1 + l;
        }

        return strs;
    }
}
