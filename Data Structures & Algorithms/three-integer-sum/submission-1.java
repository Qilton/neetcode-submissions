class Solution {
     public List<List<Integer>> threeSum(int[] nums) {
           List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for (int i = 0; i < n; i++) {
            int j = i + 1;
            int k = n - 1;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            while (j < k) {
                int sum=nums[j]+nums[k];
                if (sum== -nums[i]) {
                    List<Integer> l = new ArrayList<>();
                    l.add(nums[i]);
                    l.add(nums[j]);
                    l.add(nums[k]);
                    result.add(l);
                    j++;
                    k--;
                    while (j < k && nums[j] == nums[j - 1]) j++;

                    while (j < k && nums[k] == nums[k + 1]) k--;

                } else if (sum>= -nums[i]) {
                    k--;
                } else {
                    j++;
                }
            }
        }
        return result;
    }
}
