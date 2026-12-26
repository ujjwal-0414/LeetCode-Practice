class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> ans = new ArrayList<>();
        solve(0,num,target,"",ans,0,0);
        return ans;
    }

    private void solve(int ind,String num,int target,String cur,List<String> ans,long prev,long res){
        if(ind == num.length()){
            if(res == target)
                ans.add(cur);
            return;
        }
        String st="";
        long curRes = 0;
        for(int i=ind;i<num.length();i++){
            if(i > ind && num.charAt(ind) == '0')
                break;
            st += num.charAt(i);
            curRes = curRes * 10 +(num.charAt(i)-'0');
            if(ind == 0){
                solve(i+1,num,target,st,ans,curRes,curRes);
            }
            else{
                solve(i+1,num,target,cur + "+" + st,ans,curRes,res + curRes);

                solve(i+1,num,target,cur + "-" + st,ans,-curRes,res - curRes);

                solve(i+1,num,target,cur + "*" + st,ans,(prev * curRes),(res - prev + (prev * curRes)));
            }

        }

    }

}