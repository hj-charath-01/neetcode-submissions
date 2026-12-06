class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord)) return 0;

        Map<String, List<String>> map = new HashMap<>();
        wordList.add(beginWord);

        for (String word : wordList) {
            for (int i = 0; i < word.length(); i++) {
                String ptn = word.substring(0, i) + "*" + word.substring(i + 1);
                map.computeIfAbsent(ptn, k -> new ArrayList<>()).add(word);
            }
        }

        Set<String> seen = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);

        int ladderLen = 0;
        while(!queue.isEmpty()) {
            ladderLen++;
            int size = queue.size();

            for (int j = 0; j < size; j++) {
                String node = queue.poll();
                if (node.equals(endWord)) {
                    return ladderLen;
                }

                for (int i = 0; i < node.length(); i++) {
                    String ptn = node.substring(0, i) + "*" + node.substring(i + 1);

                    for (String nei : map.getOrDefault(ptn, Collections.emptyList())) {
                        if (!seen.contains(nei)) {
                            queue.offer(nei);
                            seen.add(nei);
                        }
                    }
                }
            }
        }

        return 0;
    }
}
