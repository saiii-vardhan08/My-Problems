class Solution {
    public int findCenter(int[][] edg) {
        
        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<edg.length;i++)
        {
            int f = edg[i][0];
            int s = edg[i][1];

            map.put(f,map.getOrDefault(f,0)+1);
            map.put(s,map.getOrDefault(s,0)+1);
        }

        for(int x : map.keySet())
        {
            if(map.get(x) == edg.length)
            {
                return x;
            }
        }

        return -1;
    }
}