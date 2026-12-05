class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(!st.isEmpty()) {
                int freq = st.peek() - 'a';
                int freq2 = ch - 'a';

                if(Math.abs(freq2 - freq) == 1 || Math.abs(freq2 - freq) == 25) {
                    st.pop();
                } else {
                    st.push(ch);
                }
            } else {
                st.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder();

        for(char ch : st) {
            sb.append(ch);
        }

        return sb.toString();
    }
}