class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j] == word.charAt(0) && find(board,i,j,0,word))
                    return true;
            }
        }
        return false;
    }
    private boolean find(char[][]board,int i,int j,int ind,String word){
        int m = board.length;
        int n = board[0].length;

        if(ind == word.length())
            return true;
        if(i<0 || j<0 || i>=m || j>=n || board[i][j] == '#')
            return false;
        if(board[i][j] != word.charAt(ind))
            return false;
        
        char temp = board[i][j];
        board[i][j] = '#';
        
        int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
        for(int[] dir : directions){
            int a = i + dir[0];
            int b = j + dir[1];
            if(find(board,a,b,ind+1,word))
                return true;
        }
        board[i][j] = temp;
        return false;
    }
}