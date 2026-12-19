class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       Map<Integer, Integer> f = new HashMap<>();
    for (int x : nums) f.merge(x, 1, Integer::sum);

     List<Integer>[] b = new List[nums.length + 1];
     f.forEach((v, c) -> {
     if (b[c] == null) b[c] = new ArrayList<>();
     b[c].add(v);
    });

    int[] r = new int[k];
    for (int c = nums.length, i = 0; i < k; c--)
    if (b[c] != null)
    for (int v : b[c])
    if (i < k) r[i++] = v;
    return r;
    }
}
