class Solution {
    public int[] twoSum(int[] numbers, int target) {
            int n=numbers.length;
        int i=0;
        int j=n-1;

        while(i<n){
            int sum=numbers[i]+numbers[j];
            if(sum==target){
                System.out.println("Number 2:"+numbers[j]);
                return new int[]{i+1,j+1};
            }else if(sum>target){
                j--;
            }else{
                i++;
            }
        }

        return new int[]{0,0};
    }
}
