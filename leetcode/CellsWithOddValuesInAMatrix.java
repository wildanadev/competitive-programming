/**
 * CellsWithOddValuesInAMatrix
 */
public class CellsWithOddValuesInAMatrix {
    public int oddCells(int m, int n, int[][] indices) {
        int ans = 0;
        int[][] matrix = new int[m][n];
        for(int i = 0; i < indices.length;i++){
            int rowi = indices[i][0];
            int coli = indices[i][1];
            for(int j = 0; j < n;j++) matrix[rowi][j]++;
            for(int j = 0; j < m;j++) matrix[j][coli]++;
        }
        for(int i[] : matrix){
            for(int j : i) {
                if((j & 1) == 1) ans++;
            }
        }
        return ans;
    }
}