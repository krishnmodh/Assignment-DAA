class Solution {
    void solve(int[] candidates,int target,List<List<Integer>> ans,List<Integer> temp, int index){
        if(target == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(index == candidates.length || target < 0){
            return;
        }
        temp.add(candidates[index]);
        solve(candidates,target-candidates[index],ans,temp,index);
        temp.remove(temp.size() - 1);
        solve(candidates,target,ans,temp,index+1);

    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(candidates,target,ans,new ArrayList<>(),0);
        return ans;
    }
}