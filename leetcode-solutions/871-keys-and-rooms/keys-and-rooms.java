class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        
        int n = rooms.size();

        boolean[] vis = new boolean[n];
        Queue<Integer> q = new LinkedList<>();

        q.offer(0);
        vis[0] = true;
        while(!q.isEmpty()){
            
            List<Integer> ls = rooms.get(q.poll());

            for(int i = 0; i < ls.size(); i++){
                int next = ls.get(i);

                if(!vis[next]){
                    vis[next] = true;
                    q.offer(ls.get(i));
                }

            }
        }

        for(int i = 0; i < n;i++){
            if(!vis[i])
                return false;
        }
        return true;

        
    }
}