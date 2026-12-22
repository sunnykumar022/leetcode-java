class Solution {
    void solve(int[] candidates, int target, int i,List<List<Integer>> res, List<Integer> temp){
        if(target==0){
            res.add(new ArrayList(temp));
            return;
        }
        if(target<0 || i== candidates.length) return;
        temp.add(candidates[i]);
        // target-=candidates[i];
        solve(candidates, target-candidates[i],i,res,temp);
        temp.remove(temp.size()-1);
        solve(candidates,target,i+1,res,temp);


    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        solve(candidates,target,0,res,temp);
        return res;
    }
}