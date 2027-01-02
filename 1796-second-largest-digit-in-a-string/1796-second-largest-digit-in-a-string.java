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

        //         Set<Integer> d=new HashSet<>();
        // for(char ch:s.toCharArray()){
        //     if(Character.isDigit(ch)){
        //         d.add(ch-'0');
        //     }
        // }
        // if(d.size()<2)return -1;
        // List<Integer> l=new ArrayList<>(d);
        // Collections.sort(l);
        // return l.get(l.size()-2);
    }
}

    
    