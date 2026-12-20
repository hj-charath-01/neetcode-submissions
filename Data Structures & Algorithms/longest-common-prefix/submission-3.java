class Trie {
    Trie[] children;
    int count;

    public Trie() {
        children = new Trie[26];
        count = 0;
    }

    public void insert(String str) {
        this.count++;
        Trie curr = this;
        for (char c : str.toCharArray()) {
            if (curr.children[c - 'a'] == null) {
                curr.children[c - 'a'] = new Trie();
            }
            curr = curr.children[c - 'a'];
            curr.count++;
        }
    }

    public void printTree() {
        printTree('*', 0);  // root has no character
    }


    private void printTree(char ch, int depth) {
    // Indent two spaces per level
        System.out.println("  ".repeat(depth) + ch + " (count=" + count + ")");

        for (int i = 0; i < 26; i++) {
            if (children[i] != null) {
                children[i].printTree((char) ('a' + i), depth + 1);
            }
        }
    }
}

class Solution {
    private Trie root;
    private String shortest;

    public String longestCommonPrefix(String[] strs) {
        root = new Trie();
        shortest = strs[0];

        int total = strs.length;

        for (String str : strs) {
            if (str.isBlank() || str.length() == 0) 
                return "";

            shortest = str.length() < shortest.length() ? str : shortest;
            root.insert(str);
        }

        root.printTree();
        for (int i = 0; i < shortest.length(); i++) {
            char c = shortest.charAt(i);
            root = root.children[c - 'a'];
            if (root.count != total) {
                return shortest.substring(0, i);
            }
        }

        return shortest;
    }
}