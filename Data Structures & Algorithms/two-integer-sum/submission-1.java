class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer,Integer> mpp=new HashMap<Integer, Integer>();
        int n = nums.length;
        for(int i=0;i<n;i++){
            int complement= target-nums[i];
            mpp.put(nums[i],i);
            if(mpp.containsKey(complement)){
                if(i!=mpp.get(complement)) {
                    return new int[]{mpp.get(complement),i};
                }
                
            }
        }
        return new int[]{0,0};
    }
}
