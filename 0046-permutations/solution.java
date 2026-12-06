class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];

        helper(nums, visited, current, result);

        return result;
    }

    void helper(int[] nums, boolean[] visited,
                List<Integer> current,
                List<List<Integer>> result) {

        // Base case
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (!visited[i]) {


                current.add(nums[i]);
                visited[i] = true;


                helper(nums, visited, current, result);

       
                current.remove(current.size() - 1);
                visited[i] = false;
            }
        }
    }
}
