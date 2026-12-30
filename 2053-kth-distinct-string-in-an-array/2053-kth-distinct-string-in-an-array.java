class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> dub = new HashSet<>();
        Set<String> uniq = new HashSet<>();

        for(String s : arr){
            if(uniq.contains(s)){
                dub.add(s);
            }else{
                uniq.add(s);
            }
        }

        for(String s : arr){
            if(!dub.contains(s)){
                k--;

                if(k==0){
                    return s;
                }
            }
        }
        return "";
    }
}