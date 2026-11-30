/*
 * File: Box.java
 * Author: Alex Ludwig
 * Course: CS249
 * Date: 11-23-2026
 *
 * Description:

 */

public class Box {

    private int startingRow;
    private int startingColumn;
    private int endingRow;
    private int endingColumn;
    private boolean isFilled;
    private char drawChar;

    /**
     * Constructor of Box Object
     * 
     * NOTE: assumes
     * sr <= er
     * sc <= ec
     * (sc/sr top left, er/ec bottom right)
     *
     * @param sr       top-left row index
     * @param sc       top-left column index
     * @param er       bottom-right row index
     * @param ec       bottom-right column index
     * @param filled   defined draw filled or perimeter only
     * @param drawChar char to draw
     * 
     */
    public Box(int sr, int sc, int er, int ec, boolean filled, char drawChar) {
        startingRow = sr;
        startingColumn = sc;
        endingRow = er;
        endingColumn = ec;
        isFilled = filled;
        this.drawChar = drawChar;
    }

    /**
     * Format data on the size of the Box
     * and the character to draw it
     * 
     * @return Formatted String - Ex: "Filled Box from (1,2) to (3,4) with char '#'"
     */ 
    public String toString() {
        if(isFilled)
            return String.format("Filled Box from (%d,%d) to (%d,%d) with char '%c'", 
                        startingRow, 
                        startingColumn, 
                        endingRow, 
                        endingColumn,
                        drawChar
                    );
        else
            return String.format("Box from (%d,%d) to (%d,%d) with char '%c'", 
                        startingRow, 
                        startingColumn, 
                        endingRow, 
                        endingColumn,
                        drawChar
                    );
    }

    /**
     * Draws the Box on a GameBoard. If the Box is NOT filled,
     * only the perimeter is drawn.
     * 
     * @param s GameBoard object to draw Box on
     */ 
    public void draw(GameBoard s) {
        // fill the whole box
        if(isFilled) {
            for(int r=startingRow; r<=endingRow; r++) {
                for(int c=startingColumn; c<=endingColumn; c++) {
                    s.setPos(r, c, drawChar);
                }
            }
        }
        // perimeter draw only
        else {
            for (int c = startingColumn; c <= endingColumn; c++) {
                s.setPos(startingRow, c, drawChar);
                s.setPos(endingRow, c, drawChar);
            }
            for (int r = startingRow; r <= endingRow; r++) {
                s.setPos(r, startingColumn, drawChar);
                s.setPos(r, endingColumn, drawChar);
            }   
        }
    }

}
