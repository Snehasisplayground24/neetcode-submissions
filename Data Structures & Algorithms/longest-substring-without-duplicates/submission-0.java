class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] next = new int[256];
        int best = 0;
        for(int l = 0 , r = 0 ; r<s.length() ; r++){
            l = Math.max(l,next[s.charAt(r)]);
            next[s.charAt(r)] = r + 1;
            best = Math.max( best, r-l+1);
        }
        return best;
    }
}
