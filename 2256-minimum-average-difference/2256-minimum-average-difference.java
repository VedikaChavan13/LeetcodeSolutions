class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long [] prefixSum= new long[n+1];
        

        prefixSum[0]=0;

        for(int i=1;i<=n;i++){
            prefixSum[i]=prefixSum[i-1]+nums[i-1];
        }

        long mindif= Long.MAX_VALUE;
        int index=0;

        for(int i=0;i<n;i++){
            long leftAvg= prefixSum[i+1]/(i+1);

            long rightAvg=0;

            if(i!=n-1){
                rightAvg= (prefixSum[n]-prefixSum[i+1])/(n-i-1);
            }

            long difference= Math.abs(rightAvg-leftAvg);

            
            if(mindif>difference){
                mindif= difference;
                index=i;
            }

            
        }

        return index;




    }
}