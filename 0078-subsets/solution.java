class Solution {
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        helper(nums, 0, new ArrayList<>());
        return result;
    }

    void helper(int[] nums, int i, List<Integer> current) {
        if (i == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }


        current.add(nums[i]);
        helper(nums, i + 1, current);


        current.remove(current.size() - 1);

    
        helper(nums, i + 1, current);
    }
}
