class Solution {
    public int secondHighest(String s) {

        int max = -1;
        int second = -1;

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if(ch >= '0' && ch <= '9') {

                int n = ch - '0';

                if(n > max) {
                    second = max;
                    max = n;
                }
                else if(n > second && n < max) {
                    second = n;
                }
            }
        }

        return second;
    }
}