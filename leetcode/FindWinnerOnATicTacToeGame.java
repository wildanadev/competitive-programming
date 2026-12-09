import java.util.ArrayList;

/**
 * FindWinnerOnATicTacToeGame
 */
public class FindWinnerOnATicTacToeGame {
public String tictactoe(int[][] moves) {
        ArrayList<int[]> a = new ArrayList<>();
        ArrayList<int[]> b = new ArrayList<>();

        for (int i = 0; i < moves.length; i++) {
            if ((i & 1) == 0)
                a.add(moves[i]);
            else
                b.add(moves[i]);
        }

        int[] freqARow = new int[3];
        int[] freqACol = new int[3];
        int isADiagonal = 0;
        int isA2Diagonal = 0;

        for (int i[] : a) {
            int row = i[0];
            int col = i[1];
            freqARow[row]++;
            freqACol[col]++;
            if (row == 0 && col == 0)
                isADiagonal++;
            if (row == 1 && col == 1)
                isADiagonal++;
            if (row == 2 && col == 2)
                isADiagonal++;
            if (row == 0 && col == 2)
                isA2Diagonal++;
            if (row == 1 && col == 1)
                isA2Diagonal++;
            if (row == 2 && col == 0)
                isA2Diagonal++;
        }

        int[] freqBRow = new int[3];
        int[] freqBCol = new int[3];
        int isBDiagonal = 0;
        int isB2Diagonal = 0;

        for (int i[] : b) {
            int row = i[0];
            int col = i[1];
            freqBRow[row]++;
            freqBCol[col]++;
            if (row == 0 && col == 0)
                isBDiagonal++;
            if (row == 1 && col == 1)
                isBDiagonal++;
            if (row == 2 && col == 2)
                isBDiagonal++;
            if (row == 0 && col == 2)
                isB2Diagonal++;
            if (row == 1 && col == 1)
                isB2Diagonal++;
            if (row == 2 && col == 0)
                isB2Diagonal++;
        }

        // check a
        if (isADiagonal == 3 || isA2Diagonal == 3)
            return "A";
        for (int i : freqARow)
            if (i == 3)
                return "A";
        for (int i : freqACol)
            if (i == 3)
                return "A";

        // check b
        if (isBDiagonal == 3 || isB2Diagonal == 3)
            return "B";
        for (int i : freqBRow)
            if (i == 3)
                return "B";
        for (int i : freqBCol)
            if (i == 3)
                return "B";

        return (a.size() + b.size() == 9) ? "Draw" : "Pending";
    }
}