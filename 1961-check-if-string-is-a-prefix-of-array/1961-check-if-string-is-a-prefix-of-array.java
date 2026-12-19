class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int l = 0;
        int r = 0;

        for (int i = 0; i < words.length; i++) {

            String word = words[i];

            for (int j = 0; j < word.length(); j++) {

                if (l >= s.length()) {
                    return false;
                }

                if (s.charAt(l) != word.charAt(j)) {
                    return false;
                }

                l++;
            }

            if (l == s.length()) {
                return true;
            }
        }

        return false;
    }
}