class Solution {
    public boolean isPalindrome(String s) {
             StringBuilder check=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isLetterOrDigit(c)){
                check.append(Character.toLowerCase(c));
            }
        }
        System.out.println(check);
        int n=check.length();
        int i=0;
        int j=n-1;
        while(i<j){
            if(check.charAt(i)!=check.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
