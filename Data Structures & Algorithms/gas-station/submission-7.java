class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int gasTotal = 0;
        int costTotal = 0;

        int start = 0;
        int tank = 0;

        for (int i = 0; i < n; i++) {
            gasTotal += gas[i];
            costTotal += cost[i];

            tank += gas[i] - cost[i];

            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }

        if (gasTotal < costTotal) {
            return -1;
        }
        
        return start == n ? -1 : start;
    }
}
