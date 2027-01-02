class Solution {
    public int findTheWinner(int n, int k) {
        int winningPosition = 0;

        for(int i = 2; i <= n ; i++){
            winningPosition = (winningPosition + k) % i;
        }
        return winningPosition + 1;
        
    }
}
