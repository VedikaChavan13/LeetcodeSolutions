class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int exact = 0;
        int replaced = 0;

        for (int j = 0; j < m; j++) {
            char ch = t.charAt(j);

            if (replaced < n && s.charAt(replaced) == ch) {
                replaced++;
            }

            if (exact < n) {
                replaced = Math.max(replaced, exact + 1);

                if (s.charAt(exact) == ch) {
                    exact++;
                }
            }

            if (replaced == n) return true;
        }

        return false;
    }
}