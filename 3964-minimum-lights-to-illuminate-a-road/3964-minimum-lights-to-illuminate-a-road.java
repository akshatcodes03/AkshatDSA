
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] maxRight = new int[n];

        Arrays.fill(maxRight, -1);

        
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                maxRight[left] = Math.max(
                    maxRight[left], right
                );
            }
        }

        
        int coveredTill = -1;
        int gap = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            coveredTill = Math.max(
                coveredTill, maxRight[i]
            );

            if (i <= coveredTill) {
                ans += (gap + 2) / 3;
                gap = 0;
            } else {
                gap++;
            }
        }

        ans += (gap + 2) / 3;

        return ans;
    }
}
