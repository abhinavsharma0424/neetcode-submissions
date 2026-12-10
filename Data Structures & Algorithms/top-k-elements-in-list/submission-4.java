class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer>frequency = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            frequency.put(nums[i], frequency.getOrDefault(nums[i],0)+1);
        }

        List<Integer>[]bucket = new List[nums.length+1];
        for(Map.Entry<Integer, Integer> e : frequency.entrySet()){
            int freq = e.getValue();
            if(bucket[freq]==null) bucket[freq]= new ArrayList<>();
            bucket[freq].add(e.getKey());
        }
        int []result=new int[k];
        int idx=0;
        int i= bucket.length-1;
        while(idx<k&&i>=1){
            if(bucket[i]!=null){
            for(int n :bucket[i]){
                result[idx++]=n;
                if(idx==k)
                return result;
            }
        }
        i--;
    }
    return result;

    }
}
