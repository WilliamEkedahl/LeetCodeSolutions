class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>(); // a list of lists containing integers
        List<Integer> currentPath = new ArrayList<>(); //a list of integers
        backtrack(0, nums, currentPath, result);
        return result;
    }

    private void backtrack(int i, int[] nums, List<Integer> currentPath, List<List<Integer>> result){
        int n = nums.length;
        if (i ==n){
            result.add(new ArrayList<>(currentPath)); //copy of current path
            return;
        }
        //dont pick number
        backtrack(i+1, nums, currentPath, result);

        //pick number
        currentPath.add(nums[i]);
        backtrack(i+1, nums, currentPath, result);
        currentPath.remove(currentPath.size() -1); //backtrack step
    }
}
