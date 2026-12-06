class Node {
    String word;
    List<String> adj;

    public Node (String word) {
        this.word = word;
        this.adj = new ArrayList<>();
    }
}

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Map<String, Node> map = new HashMap<>();
        Node root = new Node(beginWord);
        map.put(beginWord, root);

        boolean ewPresent = false;
        for (String word : wordList) {
            if (endWord.equals(word)) {
                ewPresent = true;
            }
            map.put(word, new Node(word));
            if (isAdj(beginWord, word)) {
                addWord(root, map.get(word));
            }
        }

        if(!ewPresent) {
            return 0;
        }

        for (int i = 0; i < wordList.size(); i++) {
            String word1 = wordList.get(i);
            Node node1 = map.get(word1);

            for (int j = i + 1; j < wordList.size(); j++) {
                String word2 = wordList.get(j);
                Node node2 = map.get(word2);
                if (isAdj(word1, word2)) {
                    addWord(node1, node2);
                }
            }
        }
        /* all adj nodes are added to list, below is proof 
           next have to build a graph, for shortest path traversal   
        */
        for (Map.Entry<String, Node> entry : map.entrySet()) {
            System.out.print(entry.getKey() + ": ");
            for (String word : entry.getValue().adj) {
                System.out.print(word + " ");
            }
            System.out.println();
        }

        int hops = 0;
        Queue<Node> queue = new LinkedList<>();
        Set<Node> visited = new HashSet<>();
        queue.offer(root);

        while(!queue.isEmpty()) {
            ++hops;
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                Node node = queue.poll();
                visited.add(node);

                if (node.word.equals(endWord)) {
                    return hops;
                }

                for (String word : node.adj) {
                    Node next = map.get(word);
                    if (!visited.contains(next)) {
                        queue.offer(next);
                    }
                }
            }
        }
        return 0;
    }

    private boolean isAdj(String base, String word) {
        int diff = 0;
        for (int i = 0; i < word.length(); i++) {
            if(base.charAt(i) != word.charAt(i)) {
                diff++;
            }
        }

        return diff == 1 ? true : false;
    }

    private void addWord(Node node1, Node node2) {
        node1.adj.add(node2.word);
        node2.adj.add(node1.word);
    }
}
