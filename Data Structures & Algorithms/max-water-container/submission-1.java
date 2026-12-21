class Solution {
    public int maxArea(int[] heights) {
        int n=heights.length;
        int i=0;
        int j=n-1;
        int mA=0;
        while(i<j){
            int area=Math.min(heights[i],heights[j])*(j-i);
            if(area>mA){
                mA=area;
            }
             if(heights[i]<heights[j]){
                i++;
            }else{
                j--;
            }
        }
        return mA;
    }
}
