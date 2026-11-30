import java.util.ArrayList;
import java.util.List;

/**
 * LuckyNumbersInAMatrix
 */
public class LuckyNumbersInAMatrix {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < matrix.length; i++) {
            int minValue = matrix[i][0];
            int minIndex = 0;
            boolean isLuckyNumber = true;
            for (int j = 1; j < matrix[0].length; j++)
                if (minValue > matrix[i][j]) {
                    minValue = matrix[i][j];
                    minIndex = j;
                }
            for (int j = 0; j < matrix.length; j++)
                if (matrix[j][minIndex] > minValue) {
                    isLuckyNumber = false;
                    break;
                }
            if (isLuckyNumber) {
                ans.add(minValue);
            }
        }
        return ans;
    }
}