
import java.util.*;

class Solution {
    public boolean isIsomorphic(String s, String t) {

        HashMap<Character, Character> map = new HashMap<>();
        HashMap<Character, Character> map1 = new HashMap<>();

        if (s.length() != t.length()) {
            return false;
        }

        for (int i = 0; i < s.length(); i++) {

            char val = s.charAt(i);
            char val1 = t.charAt(i);

            if (map.containsKey(val)) {
                if (map.get(val) != val1) {
                    return false;
                }
            }

            if (map1.containsKey(val1)) {
                if (map1.get(val1) != val) {
                    return false;
                }
            }

            map.put(val, val1);
            map1.put(val1, val);
        }

        return true;
    }
}
