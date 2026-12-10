class Solution {
    public int[] bestTower(int[][] towers, int[] center, int radius) {

        int maxQuality = -1;
        int[] ans = {-1, -1};

        for(int i = 0; i < towers.length; i++) {

            int x = towers[i][0];
            int y = towers[i][1];
            int q = towers[i][2];

            int distance = Math.abs(x - center[0]) +
                           Math.abs(y - center[1]);

            if(distance <= radius) {

                if(q > maxQuality ||
                  (q == maxQuality &&
                  (x < ans[0] || (x == ans[0] && y < ans[1])))) {

                    maxQuality = q;
                    ans[0] = x;
                    ans[1] = y;
                }
            }
        }

        return ans;
    }
}