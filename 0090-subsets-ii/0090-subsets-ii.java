class Solution {
    void solve(int[] nums, List<List<Integer>> ans,List<Integer> temp, int index) {
        if (index == nums.length) {
        ans.add(new ArrayList<>(temp));
        return;
    }
    temp.add(nums[index]);
    solve(nums, ans, temp, index + 1);
    temp.remove(temp.size() - 1);
    while(index+1 < nums.length && nums[index] == nums[index+1]){
    index++;
}
solve(nums,ans,temp,index+1);
}


    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
         solve(nums, res, new ArrayList<>(), 0);
        return res;

    }
}