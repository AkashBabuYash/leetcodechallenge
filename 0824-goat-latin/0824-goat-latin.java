
class Solution {
    public String toGoatLatin(String sentence) {
        String[] arr = sentence.split(" ");
        String val = "ma";

        for (int i = 0; i < arr.length; i++) {
            char key = arr[i].charAt(0);
            StringBuilder s = new StringBuilder(arr[i]);

            if (Character.toLowerCase(key) == 'a' ||
                Character.toLowerCase(key) == 'e' ||
                Character.toLowerCase(key) == 'i' ||
                Character.toLowerCase(key) == 'o' ||
                Character.toLowerCase(key) == 'u') {

                s.append(val);
            }
            else {
                String sp = arr[i].substring(1);
                s = new StringBuilder(sp);
                s.append(key);
                s.append(val);
            }

            String pe = "a".repeat(i + 1);
            s.append(pe);

            arr[i] = s.toString();
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < arr.length; i++) {
            ans.append(arr[i]);

            if (i != arr.length - 1) {
                ans.append(" ");
            }
        }

        return ans.toString();
    }
}
