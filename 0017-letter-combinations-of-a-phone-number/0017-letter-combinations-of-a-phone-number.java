class Solution {
    public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) {
            return new ArrayList<>();
        }
        return padRet("",digits);   
    }
    private static List<String> padRet(String p,String digits){
        if(digits.isEmpty()){
            ArrayList<String> ans = new ArrayList<>();
            ans.add(p);
            return ans;
        }
        int d = digits.charAt(0) - '0';
        ArrayList<String> ans = new ArrayList<>();

       int start = (d - 2) * 3;
        if (d > 7) 
            start++;

        int end = (d - 1) * 3;
        if (d == 7 || d == 9) 
            end++;
        if (d == 8 || d == 9) 
            end++;

        for(int i=start;i<end;i++){
            char ch = (char)('a' + i);
            ans.addAll(padRet(p+ch,digits.substring(1)));
        }
        return ans;
    }
}