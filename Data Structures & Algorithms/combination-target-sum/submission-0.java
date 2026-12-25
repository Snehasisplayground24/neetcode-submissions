class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        Arrays.sort(candidates);

        backtrack(candidates, target, 0, new ArrayList<>());

        return result;
    }

    void backtrack(int[] candidates, int target, int index,
                   List<Integer> path) {

        // BASE CONDITION 1: Target achieved
        if (target == 0) {
            result.add(new ArrayList<>(path));
            return;
        }

        // BASE CONDITION 2: Target exceeded
        if (target < 0) {
            return;
        }

        for (int i = index; i < candidates.length; i++) {

            // Because array is sorted, no need to check further
            if (candidates[i] > target) {
                break;
            }

            // STEP 1: TAKE
            path.add(candidates[i]);

            // STEP 2: EXPLORE (same index allows reuse)
            backtrack(candidates, target - candidates[i], i, path);

            // STEP 3: UNDO
            path.remove(path.size() - 1);
        }
    }
}
