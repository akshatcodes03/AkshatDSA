class Solution {
    public String removeOuterParentheses(String s) {
        Deque<Character> st = new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (!st.isEmpty())
                    ans.append(c);

                st.push(c);
            } 
            else {
                st.pop();

                if (!st.isEmpty())
                    ans.append(c);
            }
        }

        return ans.toString();
    }
}
