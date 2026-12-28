class Solution {
    public int findJudge(int n, int[][] trst) {
        
        int[] outdg = new int[n+1];
        int[] indg = new int[n+1];

        for(int i=0;i<trst.length;i++)
        {
            int u = trst[i][0];
            int v = trst[i][1];

            indg[v]++;
            outdg[u]++;
        }

        for(int i=1;i<=n;i++)
        {
            if(indg[i]==n-1 && outdg[i]== 0)
            {
                return i;
            }
        }
        
return -1;
    }
}