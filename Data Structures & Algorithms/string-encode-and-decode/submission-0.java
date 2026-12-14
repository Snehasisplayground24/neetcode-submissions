class Solution {

    public String encode(List<String> strs) {
        StringBuilder b = new StringBuilder();
        for(String s : strs) b.append(s.length()).append('#').append(s);
        return b.toString();

    }

    public List<String> decode(String str) {
        List<String> r = new ArrayList<>();
        for( int i = 0; i<str.length(); ){
            int h = str.indexOf('#',i);
            int n = Integer.parseInt(str.substring(i,h));
            r.add(str.substring(h+1,h+1+n));
            i = h + 1 + n;
        }
       return r;
    }
}
