class Solution {
    public int secondHighest(String s) {
        HashMap<Character,Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch >= '0' && ch <= '9') {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        if(map.size() <= 1) {
            return -1;
        }

        int Max = -1;
        int second = -1;

        for(char x : map.keySet()) {
            int num = x - '0';

            if(num > Max) {
                second = Max;
                Max = num;
            }
            else if(num > second) {
                second = num;
            }
        }

        return second;
    }
}