class Solution {
    public int longestBeautifulSubstring(String word) {
        HashSet<Character> set = new HashSet<>();
        int l = 0;
        int max = 0;

        while (l < word.length() && word.charAt(l) != 'a') {
            l++;
        }

        if (l == word.length()) return 0;

        int r = l;

        while (r < word.length()) {
            char c = word.charAt(r);

            if (r > l && c < word.charAt(r - 1)) {
                l = r;
                set.clear();
            }

            set.add(c);

            if (set.size() == 5) {
                max = Math.max(max, r - l + 1);
            }

            r++;
        }

        return max;
    }
}