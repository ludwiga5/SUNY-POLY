/*
 * File: Driver.java
 * Author: Alex Ludwig
 * Course: CS249
 * Date: 11-23-2026
 *
 * Description:
 * 
 * Houses main method for using Box.java and GameBoard.java
 * methods & objects
 * 
 * 
 */

public class Driver {
    public static void main(String[] args) {
        
        GameBoard board = new GameBoard(10, 10, '0');
        System.out.println(board.toString()+"\n");

        // default output
        System.out.println(board.getBoardString());
        System.out.println("\n=== Board test: ===\n");

        // setPos() test
        // sets index row 5 to '1's
        for(int i=0; i<board.getColCnt(); i++)
            board.setPos(11, i, '1');
        System.out.println("Calling setPos() on row 5. Expected to set row to '1'");
        System.out.println(board.getBoardString());

        // getPos() test ('1' expected)
        System.out.println("Calling getPos(5, 0). Expected Value: '1'");
        System.out.println(board.getPos(5, 0));

        // clear() test
        System.out.println("\n=== Clear Test: ===");
        System.out.println("Calling clear(). Expected board set to all '0's");
        board.clear();
        System.out.println(board.getBoardString());

        // box test
        Box emptyBox = new Box(3, 3, 7, 7, false, '1');
        Box filledBox = new Box(3, 3, 7, 7, true, '1');
        System.out.println("Empty box:");
        System.out.println(emptyBox.toString());
        System.out.println("\nFilled box:");
        System.out.println(filledBox.toString());


        // empty test
        emptyBox.draw(board);
        System.out.println("\n=== Box test: ===\nExpected box perimiter to be drawn on board (3,3 to 7,7)");
        System.out.println(board.getBoardString());

        board.clear();

        // filled test
        filledBox.draw(board);
        System.out.println("=== Box test: ===\nExpected filled box to be drawn on board (3,3 to 7,7)");
        System.out.println(board.getBoardString());
    }
}