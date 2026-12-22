class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> mpp = new HashMap<Character, Integer>();

        if(s.isEmpty()){
            return 0;
        }

        int max = 1;
        int left = 0;
        int right = 1;
        mpp.put(s.charAt(0), 0);

        while (right < s.length()) {
            if (mpp.containsKey(s.charAt(right))) {
                left = Math.max(left, mpp.get(s.charAt(right)) + 1);
            }
            mpp.put(s.charAt(right),right);
            int length = right - left + 1;
            if (length > max) {
                max = length;
            }

            right++;
        }
        return max;
    }
}
