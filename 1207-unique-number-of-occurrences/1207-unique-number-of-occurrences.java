class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Set<Integer> set = new HashSet<>();
        Set<Integer> value = new HashSet<>();
        for(int n : arr){
            set.add(n);
        }
        for(int n : set){
            int count = 0;
            for(int x : arr){
                if(x == n){
                    count++;
                }
            }
            if(!value.add(count)){
                return false;
            }
        }
        return true;
    }
}