class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n=nums.length;
        HashSet<Integer> dupes = new HashSet<>();
        for(int i=0;i<n;i++){
            dupes.add(nums[i]);
        }

        if(dupes.size()!=nums.length){
            return true;
        }
        return false;
    }
}