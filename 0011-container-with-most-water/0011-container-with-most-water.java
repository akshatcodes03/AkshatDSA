class Solution {
    public int maxArea(int[] height) {

        int l = 0, r = height.length - 1;
        int ans = 0;

        while (l < r) {

            int h = Math.min(height[l], height[r]);
            ans = Math.max(ans, h * (r - l));

            // Chhoti height ko skip karo, faltu candidates hatao 💀
            if (height[l] <= height[r]) {
                while (l < r && height[l] <= h) l++;
            } else {
                while (l < r && height[r] <= h) r--;
            }
        }

        return ans;
    }
}
