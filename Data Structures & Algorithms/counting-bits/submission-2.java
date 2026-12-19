class Solution {
    public int[] countBits(int n) {
        int[] output = new int[n + 1];
        int offset = 1;

        for (int i = 1; i <= n; i++) {
            if (offset * 2 == i) {
                offset = i;
            }

            output[i] = 1 + output[i - offset];
        }

        return output;
    }
}
