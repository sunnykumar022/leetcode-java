class Solution {
    void solve(int nums[],int i,List<List<Integer>> res,List<Integer> temp){
        if(i==nums.length){
            res.add(new ArrayList(temp));
            return;
        }
        
        temp.add(nums[i]);
        solve(nums,i+1,res,temp);
        temp.remove(temp.size()-1);
        while(i+1 < nums.length && nums[i]==nums[i+1] ){
            i++;
        }
        solve(nums,i+1,res,temp);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        solve(nums,0,res,temp);
        return res;
    }
}