class Solution {
    public boolean isValidSudoku(char[][] board) {
        //each row
        for(int i=0;i<9;i++){
            HashSet<Character> set =new HashSet<>();
            for(int j=0;j<9;j++){
                char ch = board[i][j];
                if(ch!='.'){
                    if(!set.add(ch)) return false;
                }
            }
        }
        //each column
        for(int j=0;j<9;j++){
            HashSet<Character> set =new HashSet<>();
            for(int i=0;i<9;i++){
                char ch = board[i][j];
                if(ch!='.'){
                    if(!set.add(ch)) return false;
                }
            }
        }
        //3x3 boxes
        for(int r=0;r<9;r+=3){
            for(int c=0;c<9;c+=3){
                HashSet<Character> set =new HashSet<>();
                for(int i=r;i<r+3;i++){
                    for(int j=c;j<c+3;j++){
                        char ch = board[i][j];
                        if(ch!='.'){
                            if(!set.add(ch)) return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
