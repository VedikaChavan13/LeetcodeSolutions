class Solution {
    public int maxSubArrayLen(int[] nums, int k) {
        int n=nums.length;

        HashMap<Integer, Integer> map= new HashMap<>();

        map.put(0,-1);
        int maxLen=0;
        int prefix=0;

        for(int i=0;i<n;i++){
            prefix +=nums[i];

            int required=prefix-k;

            if(map.containsKey(required)){
                int len= i-map.get(required);
                maxLen= Math.max(maxLen, len);
            }

            map.putIfAbsent(prefix,i);
        }

        return maxLen;
    }
}