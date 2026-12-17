class Solution {
    public int longestConsecutive(int[] nums) {
          HashSet<Integer> set=new HashSet<Integer>();
        for(int i:nums){
            set.add(i);
        }
        int l=0;

        for(int i:set){
            int len=1;
            if(!set.contains(i-1)){
                while (set.contains(i+1)){
                    len=len+1;
                    i++;
                }
            }
            if(len>l){
                l=len;
            }
        }
        return l;
    }
}
