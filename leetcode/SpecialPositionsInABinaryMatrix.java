/**
 * SpecialPositionsInABinaryMatrix
 */
public class SpecialPositionsInABinaryMatrix {
    public int numSpecial(int[][] mat) {
        int ans = 0;
        for (int i = 0; i < mat.length; i++) {
            int colIdx = -1;
            int isHasOneRow = 0;
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == 1) {
                    isHasOneRow++;
                    colIdx = j;
                }
            }
            if (isHasOneRow == 1) {
                int isHasOneCol = 0;
                for (int j = 0; j < mat.length; j++) {
                    if (mat[j][colIdx] == 1)
                        isHasOneCol++;
                }
                if (isHasOneCol == 1)
                    ans++;
            }
        }
        return ans;
    }
}