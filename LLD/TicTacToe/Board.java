
public class Board {

    private Symbol[][] grid = new Symbol[3][3];

    public boolean isEmptyCell(int row, int col) {
        if (grid[row][col] == null) {
            return true;
        }
        return false;
    }

    public void markOnGrid(int row, int col, Players player) {
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            throw new IllegalArgumentException("Invalid position");
        }
        
        if(!isEmptyCell(row,col)){
           throw new IllegalArgumentException("Cell already filled");
        }
        
        
        else {
            grid[row][col] = player.getSymbol();
        }
    }

    public boolean hasWinningLine(Symbol symbol) {
        for (int i = 0; i < 3; i++) {
            // rows
            if (grid[i][0] == symbol && grid[i][1] == symbol && grid[i][2] == symbol) {
                return true;
            }

            // columns
            if (grid[0][i] == symbol && grid[1][i] == symbol && grid[2][i] == symbol) {
                return true;
            }

        }

        // Topleft to bottom right diagonal
        if (grid[0][0] == symbol && grid[1][1] == symbol && grid[2][2] == symbol) {
            return true;
        }

        if (grid[2][0] == symbol && grid[1][1] == symbol && grid[0][2] == symbol) {
            return true;
        }
        return false;
    }

    public void displayBoard() {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                if (grid[i][j] == null) {
                    System.out.print(" - ");
                } else {
                    System.out.print(" "+grid[i][j] + " " ) ;
                }
            }
            System.out.println();
        }
    }
}
