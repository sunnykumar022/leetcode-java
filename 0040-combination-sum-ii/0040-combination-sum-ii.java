class Solution {
    void solve(int[] candidates, int i, int sum, List<List<Integer>> res, List<Integer> temp, int target) {
        if (sum == target) {
            res.add(new ArrayList<>(temp));
            return;
        }
        if (i == candidates.length || sum > target) {
            return;
        }

        // 1. Pick the current element (move to i + 1 and update sum)
        temp.add(candidates[i]);
        solve(candidates, i + 1, sum + candidates[i], res, temp, target);
        temp.remove(temp.size() - 1);

        // 2. Skip duplicates before the "not pick" branch
        while (i + 1 < candidates.length && candidates[i] == candidates[i + 1]) {
            i++;
        }

        // 3. Do not pick the current element
        solve(candidates, i + 1, sum, res, temp, target);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        Arrays.sort(candidates);
        solve(candidates, 0, 0, res, temp, target);
        return res;
    }
}
