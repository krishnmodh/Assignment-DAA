class Solution {
    public boolean checkValidGrid(int[][] grid) {
        return solve(grid,0,0,grid.length,0);
    }
    private boolean solve(int[][] grid,int row,int column,int n,int value){
        if(row < 0 || column < 0){
            return false;
        }
        if(row >= n || column >= n || grid[row][column] != value){
            return false;
        }
        if(value == n*n-1){
            return true;
        }
        boolean ans1 = solve(grid,row-2,column+1,n,value+1);
        boolean ans2 = solve(grid,row-1,column+2,n,value+1);
        boolean ans3 = solve(grid,row+1,column+2,n,value+1);
        boolean ans4 = solve(grid,row+2,column+1,n,value+1);
        boolean ans5 = solve(grid,row+2,column-1,n,value+1);
        boolean ans6 = solve(grid,row+1,column-2,n,value+1);
        boolean ans7 = solve(grid,row-1,column-2,n,value+1);
        boolean ans8 = solve(grid,row-2,column-1,n,value+1);

        return ans1||ans2||ans3||ans4||ans5||ans6||ans7||ans8;

    }
}