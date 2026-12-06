class Solution {
    public List<List<Integer>> combinationSum2(
        int[] candidates, int target) {

        Arrays.sort(candidates);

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

        helper(candidates, i + 1,
               target - candidates[i], current, result);

   
        current.remove(current.size() - 1);


        while (i + 1 < candidates.length &&
               candidates[i] == candidates[i + 1]) {
            i++;
        }


        helper(candidates, i + 1, target, current, result);
    }
}
