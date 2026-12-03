/**
 * MatrixDiagonalSum
 */
public class MatrixDiagonalSum {
    public int diagonalSum(int[][] mat) {
        int ans = 0;
        for(int i = 0; i < mat.length;i++) ans += mat[i][i];
        for(int i = mat.length-1; i >=0; i--) ans += mat[mat.length -1 - i][i];
        if(mat.length % 2 == 1) ans -= mat[mat.length/2][mat.length/2];
        System.out.println(-5 % 2);
        return ans;
    }
}