class Solution {
    public long appealSum(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        long ans = 0;
        long curr = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            int prev = map.getOrDefault(ch, -1);

            curr += right - prev;

            map.put(ch, right);

            ans += curr;
        }

        return ans;
    }
}