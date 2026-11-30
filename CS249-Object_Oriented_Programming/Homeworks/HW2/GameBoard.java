/*
 * File: GameBoard.java
 * Author: Alex Ludwig
 * Course: CS249
 * Date: 11-23-2026
 *
 * Description:

 */

public class GameBoard {
    
    private char[][] board;
    private char defaultChar;
    private int rowCnt;
    private int colCnt;

    /**
     * Constructor of GameBoard Object
     *
     * @param rowCt     establish the row size of the GameBoard
     * @param colCt     establish the column size of the GameBoard
     * @param fillChar  establish a default character to fill all indices of the GameBoard
     * 
     */
    public GameBoard(int rowCt, int colCt, char fillChar) {
        // initialize
        rowCnt = rowCt;
        colCnt = colCt;
        defaultChar = fillChar;
        board = new char[rowCnt][colCnt];

        // fill board
        clear();
    }

    /**
     * Sets the GameBoard board[][] back to its default state
     */
    public void clear() {
        // fill the default game board state
        for(int r=0; r<rowCnt; r++) {
            for(int c=0; c<colCnt; c++) {
                board[r][c] = defaultChar;
            }
        }
    }

    /**
     * @return GameBoard's rowCnt able
     */
    public int getRowCnt() {
        return rowCnt;
    }

    /**
     * @return GameBoard's colCnt variable
     */
    public int getColCnt() {
        return colCnt;
    }

    /**
     * Checks that row and col are within the bounds of 0 to count
     * explicitly for ROW and COL respectively
     * 
     * @param row the row index to check
     * @param col the column index to check
     * 
     * @return validitiy of a position on GameBoard
     */
    public boolean isValidPosition(int row, int col) {
        if(row < rowCnt && 
           row >= 0 &&
           col < colCnt &&
           col >= 0
        )
            return true;

        return false;
    }

    /**
     * Gets the character at a position on GameBoard if valid.
     * NOTE: Space character returned if invalid
     * 
     * @param row the row index to get
     * @param col the column index to get
     * 
     * @return char from board position
     */
    public char getPos(int row, int col) {
        if(isValidPosition(row, col))
            return(board[row][col]);

        return ' ';
    }

    /**
     * Sets the character at a position on GameBoard if valid
     * 
     * @param row the row index to set
     * @param col the column index to set
     * @param newChar the new character to set
     * 
     * @return boolean indicating successfulness of position setting
     */
    public boolean setPos(int row, int col, char newChar) {
        if(isValidPosition(row, col)) {
            board[row][col] = newChar;
            return true;
        }
        return false;
    }

    /**
     * Format data on the size of the GameBoard
     * and the default character to fill it
     * 
     * @return Formatted String - Ex: "5 x 4 GameBoard (default: #)"
     */ 
    public String toString() {
        return String.format("%d x %d GameBoard (default: %c)", rowCnt, colCnt, defaultChar);
    }

    /**
     * Format GameBoard for printout
     * 
     * Ex:
     * 
     * "$$$$\n$$$$\n$$$@\n$$$$\n$$$$\n"
     * 
     * "$$$$
     *  $$$$
     *  $$$@
     *  $$$$
     *  $$$$""
     * 
     * @return Formatted String 
     * 
     */ 
    public String getBoardString() {

        String boardString = "";

        for(int r=0; r<rowCnt; r++) {
            for(int c=0; c<colCnt; c++) {
                boardString += board[r][c];
            }
            boardString += '\n';
        }
        return boardString;
    }

}
