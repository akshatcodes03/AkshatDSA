class Solution {
    public long appealSum(String s) {
        int[] arr = new int[26];
        Arrays.fill(arr, -1);
        long curr = 0;
        long ans = 0;

        for(int i = 0 ; i<s.length(); i++){
            int ch = s.charAt(i) - 'a';
            curr += i - arr[ch];
            ans += curr;
            arr[ch] = i;
        }
        return ans;
    }
}