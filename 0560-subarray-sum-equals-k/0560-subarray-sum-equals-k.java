class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map= new HashMap<>();

        int pre=0;
        int count=0;
        map.put(0,1);

        for(int i=0 ;i<nums.length;i++){
            pre+=nums[i];

            int required=pre-k;

            if(map.containsKey(required)){
                count+=map.get(required);
            }


            map.put(pre, map.getOrDefault(pre, 0) + 1);
        }

        return count;
    }
}