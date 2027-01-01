class Solution {
    String[] no = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        if(digits.length() == 0){
            return ans;
        }
        solve(digits,"",ans,0);
        return ans;
    }
    void solve(String digits,String current,List<String> ans,int index){
        if(index == digits.length()){
            ans.add(current);
            return;
        }

        String dig = no[digits.charAt(index)-'0'];
        for(int i=0;i<dig.length();i++){
            solve(digits,current+dig.charAt(i),ans,index+1);
        }
    }
}