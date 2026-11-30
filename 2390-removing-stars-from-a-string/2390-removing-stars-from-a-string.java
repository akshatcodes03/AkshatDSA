class Solution {
    public String removeStars(String a) {
        Stack<Character> s = new Stack<>();
        for(char c : a.toCharArray()){
            if(c=='*'){
                s.pop();
            }else{
                s.push(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char c : s){
            sb.append(c);
        }
        return sb.toString();
    }
}