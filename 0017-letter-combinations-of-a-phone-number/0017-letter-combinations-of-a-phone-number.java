class Solution {
    public List<String> letterCombinations(String digits) {
        String[] str={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> ans=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        solve(str,ans,digits,sb,0);
        return ans;
    }
    void solve(String []str,List<String> ans,String digits,StringBuilder sb,int i ){
        if(i>=digits.length()){
            ans.add(sb.toString());
            return;
        }
        int index=digits.charAt(i)-'0';
        String letter=str[index];
        for(int j=0;j<letter.length();j++){
            char ch=letter.charAt(j);
            sb.append(ch);
            solve(str,ans,digits,sb,i+1);
            sb.deleteCharAt(sb.length()-1);
            
        }
    }
}