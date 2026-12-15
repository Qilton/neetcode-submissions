class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n=nums.length;
        int product=1;
        int productwithoutzeros=1;
        int[] result=new int[n];
        int zeroCount=0;

        for(int i=0;i<n;i++){
            if(nums[i]==0){
                zeroCount++;
            }
            if(nums[i]!=0) {
                productwithoutzeros = productwithoutzeros * nums[i];
            };
            product=product*nums[i];
        }
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                if(zeroCount==1){
                    result[i]=productwithoutzeros;
                }else{
                    result[i]=0;
                }

            }else{
                result[i]=product/nums[i];
            }

        }
        return result;
    }
}  
