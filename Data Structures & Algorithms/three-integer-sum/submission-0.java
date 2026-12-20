class Solution {
     public List<List<Integer>> threeSum(int[] nums) {
        // TODO: Implement from scratch (no AI!)
        HashSet<List<Integer>> result = new HashSet<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            HashMap<Integer, Integer> mpp = new HashMap<Integer, Integer>();
            for (int j = i + 1; j < n; j++) {

                int comp = -(nums[j] + nums[i]);
                if (mpp.containsKey(comp)) {
                    List<Integer> l = new ArrayList<>();
                    l.add(nums[i]);
                    l.add(nums[j]);
                    l.add(comp);
                    Collections.sort(l);
                    result.add(l);
                }
                mpp.put(nums[j], j);

            }
        }
        return new ArrayList<>(result);
    }
}
