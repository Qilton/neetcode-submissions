class Solution {
    public boolean isValidSudoku(char[][] board) {
          HashSet<Character> cols = new HashSet<>();

        //row check
        for(int i=0;i<9;i++){
            HashSet<Character> rows = new HashSet<>();
            for(int j=0;j<9;j++){
                if (board[i][j] == '.') continue;
                if(!rows.add(board[i][j])) {
                   return false;
                }
            }
        }

        //column check
        for(int i=0;i<9;i++){
            HashSet<Character> rows = new HashSet<>();
            for(int j=0;j<9;j++){
                if (board[j][i] == '.') continue;
                if(!rows.add(board[j][i])) {
                    return false;
                }
            }
        }

        //3x3 check
        for(int i=0;i<9;i+=3){
            for(int j=0;j<9;j+=3){
                HashSet<Character> box = new HashSet<>();
                for(int dr=0;dr<3;dr++){
                    for(int dc=0;dc<3;dc++){
                        if (board[i+dr][j+dc] == '.') continue;
                        if(!box.add(board[i+dr][j+dc])){
                            return false;
                        }
                    }

                }

            }
        }
        return true;
    }
}
