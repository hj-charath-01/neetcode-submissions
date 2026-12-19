class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }

        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int value : hand) {
            map.put(value, map.getOrDefault(value, 0) + 1);
        }

        while(!map.isEmpty()) {
            int start = map.firstKey();

            for (int i = 0; i < groupSize; i++) {
                int count = map.getOrDefault(start + i, 0);
                if (count == 0) {
                    return false;
                }

                if (count == 1) {
                    map.remove(start + i);
                } else {
                    map.put(start + i, count - 1);
                }
            }
        }

        return true;
    }
}
