class Solution {
    private static final int NEW_BULB_REACH = 1;
    public int minLights(int[] lights) {
        boolean[] lit = markIlluminated(lights);
        int n = lights.length;
        int additionalBulbs = 0;

        int i = 0;
        while (i < n) {
            if (lit[i]) {
                i++;
            } else {
                additionalBulbs++;
                i += 2 * NEW_BULB_REACH + 1; 
            }
        }
        return additionalBulbs;
    }

    
    private boolean[] markIlluminated(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int power = lights[i];
            if (power > 0) {
                diff[Math.max(0, i - power)]++;
                diff[Math.min(n - 1, i + power) + 1]--;
            }
        }

        boolean[] lit = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            lit[i] = active > 0;
        }
        return lit;
        
    }
}