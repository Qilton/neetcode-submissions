class Solution {
    public int[] topKFrequent(int[] nums, int k) {
         int n=nums.length;
        int[] result=new int[k];
        int c=0;
        HashMap<Integer,Integer> mpp=new HashMap<>();
        PriorityQueue<Map.Entry<Integer, Integer>> minheap =
                new PriorityQueue<>(
                        (a, b) -> a.getValue() - b.getValue()
                );

        for(int i=0;i<n;i++){
            if(mpp.containsKey(nums[i])){
                mpp.put(nums[i],mpp.get(nums[i])+1);
            }else{
                mpp.put(nums[i],1);
            }
        }

        mpp.forEach((key,value)->{
                minheap.offer(Map.entry(key,value));
                if(minheap.size()>k){
                    minheap.poll();
                }
        });

      for(int i=0;i<k;i++){
          result[i]=minheap.poll().getKey();
      }
        return result;
    }
}
