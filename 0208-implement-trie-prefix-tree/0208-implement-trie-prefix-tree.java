class Trie {

    private static class Node{
        Node[] children = new Node[26];
        boolean isEndOfWord = false;

    }
    
    private final Node root;

    public Trie() {
        root = new Node();
    }
    
    public void insert(String word) {
         Node curr = root;

         for(int i =  0; i < word.length(); i++){

            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
         }
         curr.isEndOfWord = true;



    }
    
    public boolean search(String word) {
        Node node = traverse(word);
        return node != null && node.isEndOfWord;

    }
    
    public boolean startsWith(String prefix) {
        return traverse(prefix) != null;
        
        
    }

    private Node traverse(String str) {
        Node curr = root;
        for (int i = 0; i < str.length(); i++) {
            int idx = str.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return null;
            }
            curr = curr.children[idx];
        }
        return curr;
    }


}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */