class Solution {
    public int maxProfit(int[] prices) {
       int min = Integer.MAX_VALUE, best = 0;
       for(int x : prices){
        min = Math.min(min,x);
        best = Math.max(best, x- min);
       }
        return best;
    }
}
