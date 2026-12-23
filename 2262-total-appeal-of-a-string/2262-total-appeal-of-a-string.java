class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long curr = 0;
        long ans = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            int index = ch - 'a';

            curr += i - last[index];

            last[index] = i;

            ans += curr;
        }

        return ans;
    }
}
