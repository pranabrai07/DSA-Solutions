

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;
        int count = 0;

        // Find uncovered positions
        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0) {
                // Install an additional bulb at i + 1,
                // or at the last position if i is the last position.
                count++;

                int right = Math.min(n - 1, i + 2);

                active++;

                // Remove its coverage after the right boundary
                diff[right + 1]--;
            }
        }

        return count;
    }
}
