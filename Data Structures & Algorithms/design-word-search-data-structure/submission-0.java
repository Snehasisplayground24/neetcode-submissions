class WordDictionary {
    class TrieNode{
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }
    TrieNode root;

    public WordDictionary() {
        root = new TrieNode();

    }

    public void addWord(String word) {
        TrieNode node = root;
        for(int i = 0; i<word.length(); i++){
            int index = word.charAt(i) - 'a';
            if(node.children[index] == null){
                node.children[index] = new TrieNode();
            }
            node =  node.children[index];
        }
          node.isEnd = true;

    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }
     private boolean dfs(TrieNode node, String word, int index) {

        if (index == word.length()) {
            return node.isEnd;
        }

        char ch = word.charAt(index);

        if (ch != '.') {
            int i = ch - 'a';

            if (node.children[i] == null) {
                return false;
            }

            return dfs(node.children[i], word, index + 1);
        }

        for (int i = 0; i < 26; i++) {

            if (node.children[i] != null) {

                if (dfs(node.children[i], word, index + 1)) {
                    return true;
                }
            }
        }

        return false;
    }
}
