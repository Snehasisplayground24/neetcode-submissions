class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       Map<String,List<String>> res = new HashMap<>();
       for(String s : strs){
        char[] c = new char[26];
        for(char ch : s.toCharArray())
         c[ch - 'a']++;
         res.computeIfAbsent(new String(c), x-> new ArrayList<>()).add(s);
       }
       return new ArrayList<>(res.values());
    }
}
