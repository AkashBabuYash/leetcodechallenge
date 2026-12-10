
class Solution {

    static class Node {
        Node[] childrens = new Node[26];
        boolean eow;

        Node() {
            eow = false;
        }
    }

    static Node root = new Node();

    public static void insertval(String word) {
        Node curr = root;

        for(int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if(curr.childrens[idx] == null) {
                curr.childrens[idx] = new Node();
            }

            curr = curr.childrens[idx];
        }

        curr.eow = true;
    }

    public static boolean valid(String word) {
        Node curr = root;

        for(int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if(curr.childrens[idx] == null) {
                return false;
            }

            curr = curr.childrens[idx];
        }

        return curr.eow;
    }

    public static boolean check(String word, int idx, int[] dp) {

        if(idx == word.length()) {
            return true;
        }

        if(dp[idx] != -1) {
            return dp[idx] == 1;
        }

        for(int i = idx; i < word.length(); i++) {

            String sub = word.substring(idx, i + 1);

            if(valid(sub) && check(word, i + 1, dp)) {
                dp[idx] = 1;
                return true;
            }
        }

        dp[idx] = 0;
        return false;
    }

    public boolean wordBreak(String s, List<String> wordDict) {

        root = new Node();

        for(String word : wordDict) {
            insertval(word);
        }

        int[] dp = new int[s.length()];

        Arrays.fill(dp, -1);

        return check(s, 0, dp);
    }
}
