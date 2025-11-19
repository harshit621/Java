import java.util.*;
public class Tries {
    static class TrieNode {
        HashMap<Character, TrieNode> map;
        boolean isEndOfWord;

        TrieNode() {
        map = new HashMap<>();
        isEndOfWord = false;
        } 
    }

    public static TrieNode insert(TrieNode root, String word) {
        if(root == null) root = new TrieNode();
        TrieNode cur = root;
        for(int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if(!cur.map.containsKey(ch)) {
                cur.map.put(ch, new TrieNode());
            }
            cur = cur.map.get(ch);
        }
        cur.isEndOfWord = true;
        return root;
    }

    public static boolean search(TrieNode root, String word) {
        if(root == null) return false;
        TrieNode cur = root;
        for(int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if(!cur.map.containsKey(ch)) {
                return false;
            }
        }
        // if(cur.isEndOfWord) return true;
        // return false;
        return cur.isEndOfWord;
    }

    public static void main(String[] args) {
        TrieNode root = new TrieNode();

        root = insert(root, "abc");

        System.out.println(search(root, "abc"));


    }

}
