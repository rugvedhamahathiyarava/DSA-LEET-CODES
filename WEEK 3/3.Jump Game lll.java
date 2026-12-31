class Solution {
    public boolean canReach(int[] arr, int start) {
        int n = arr.length;
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited[start] = true;

        while(!queue.isEmpty()){
            int curr = queue.poll();

            if(arr[curr] == 0){
                return true;
            }
            int[] nextIndices = {curr = arr[curr], curr - arr[curr]};
            for(int next : nextIndices){
                if(next >= 0 && next < n && !visited[next]){
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
        return false;
        
    }
}
