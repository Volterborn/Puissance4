package Puissance4Console;

public class Plateau {
    public static final int ROWS = 6;
    public static final int COLS = 7;
    public static final char VIDE = '*';

    private char[][] grid = new char[ROWS][COLS];

    public Plateau(){
        for(int row = 0; row < ROWS; row++){
            for(int colonne = 0; colonne < COLS; colonne++){
                grid[row][colonne] = VIDE;
            }
        }
    }
    public boolean colonnePleine(int col){
        return grid[0][col] != VIDE;
    }

    public int jeton(int col, char symbole){
        for (int i = ROWS - 1; i >= 0; i--){
            if (grid[i][col] == VIDE){
                grid[i][col] = symbole;
                return i;
            }
        }
        return -1;
    }
    public boolean estPleine(){
        for(int c = 0; c < COLS; c++){
            if(grid[0][c] == VIDE){
                return false;
            }

        }
        return true;
    }
    public void print(){
        System.out.println();
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
        for (int j = 1; j <= COLS ; j++) {
            System.out.print(j + " ");
        }
        System.out.println("\n");
    }

    public boolean victoire(int row, int col, char symbol){
        return (count(row, col, 0, 1, symbol) + count(row, col, 0, -1, symbol) - 1 >= 4) ||
                (count(row, col, 1, 0, symbol) + count(row, col, -1, 0, symbol) - 1 >= 4) ||
                (count(row, col, 1, 1, symbol) + count(row, col, -1, -1, symbol) - 1 >= 4) ||
                (count(row, col, 1, -1, symbol) + count(row, col, -1, 1, symbol) - 1 >= 4);
    }

    private int count(int r, int c, int dr, int dc, char symbol){
        int count = 0;
        while(r >= 0 && r < ROWS && c >= 0 && c < COLS && grid[r][c] == symbol){
            count++;
            r += dr;
            c += dc;
        }
        return count;
    }
}
