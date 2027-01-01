class Solution {
    public int sumSubarrayMins(int[] arr) {
        int[]nse = findNse(arr);
        int[]pse = findPse(arr);
        long total = 0;
        int mod = (int)(1e9+7);
        for(int i=0;i<arr.length;i++){
            long left = i - pse[i];
            long right = nse[i] - i;
            long freq = left*right;
            long val = (freq*arr[i])%mod;
            total = (total+val)%mod;
        }
        return (int)total;
    }
    private int[]findNse(int[]arr){
        int n=arr.length;
        int[]ans = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
                st.pop();
            ans[i] = !st.isEmpty() ? st.peek():n;
            st.push(i);
        }
        return ans;
    }
    private int[]findPse(int[]arr){
        int n=arr.length;
        int[]ans = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()] > arr[i])
                st.pop();
            ans[i] = !st.isEmpty() ? st.peek():-1;
            st.push(i);
        }
        return ans;
    }
}