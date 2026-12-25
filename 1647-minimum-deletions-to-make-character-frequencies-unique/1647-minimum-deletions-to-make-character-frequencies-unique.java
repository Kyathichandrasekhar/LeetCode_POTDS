class Solution {
    public int minDeletions(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Step 1: Count character frequencies
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Store frequencies that are already used
        HashSet<Integer> set = new HashSet<>();

        int deletions = 0;

        // Step 3: Make every frequency unique
        for (int freq : map.values()) {

            while (freq > 0 && set.contains(freq)) {
                freq--;
                deletions++;
            }

            if (freq > 0) {
                set.add(freq);
            }
        }

        return deletions;
    }
}