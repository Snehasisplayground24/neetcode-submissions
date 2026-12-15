class Solution {
    public boolean isPalindrome(String s) {
        String t = s.toLowerCase().replaceAll("[^a-z0-9]","");
        return new StringBuilder(t).reverse().toString().equals(t);
        
    }
}
