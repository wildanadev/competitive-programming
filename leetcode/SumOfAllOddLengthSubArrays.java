/**
 * SumOfAllOddLengthSubArrays
 */
public class SumOfAllOddLengthSubArrays {
    public int sumOddLengthSubarrays(int[] arr) {
        int ans = 0;
        for (int i = 0; i < arr.length; i += 2) {
            int sum = 0;
            int j = 0;
            for (; j < i + 1; j++)
                sum += arr[j];
            ans += sum;
            for (int k = j; k < arr.length; k++) {
                sum -= arr[k - j];
                sum += arr[k];
                ans += sum;
            }
        }
        return ans;
    }
}