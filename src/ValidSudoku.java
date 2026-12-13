import java.util.*;

public class ValidSudoku {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Character,List<int[]>> map=new HashMap<>();
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]=='.'){
                    continue;
                }
                if(map.containsKey(board[i][j])){
                    List<int[]> pos=map.get(board[i][j]);
                    if(duplicatePosition(pos,i,j)){
                        return false;
                    }
                }
                map.computeIfAbsent(board[i][j],k->new ArrayList<>()).add(new int[]{i,j});
            }
        }
        return true;
    }
    private boolean duplicatePosition(List<int[]> pos,int row,int col){
        int startRow=(row/3)*3,startCol=(col/3)*3;
        for(int[] arr:pos){
            int currRow=arr[0];
            int currCol=arr[1];
            if(currRow==row || currCol==col){
                return true;
            }
            boolean r=startRow<=currRow && currRow<=startRow+3-1;
            boolean c=startCol<=currCol && currCol<=startCol+3-1;
            if(r && c){
                return true;
            }
        }
        return false;
    }
}
