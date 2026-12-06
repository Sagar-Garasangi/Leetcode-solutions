class Solution {
    public List<List<Integer>> combinationSum(
        int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        helper(candidates, 0, target, current, result);

        return result;
    }

    void helper(int[] candidates, int i, int target,
                List<Integer> current,
                List<List<Integer>> result) {

        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        if (target < 0 || i == candidates.length)
            return;

        current.add(candidates[i]);
        helper(candidates, i, target - candidates[i],
               current, result);


        current.remove(current.size() - 1);


        helper(candidates, i + 1, target,
               current, result);
    }
}
