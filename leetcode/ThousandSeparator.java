/**
 * ThousandSeparator
 */
public class ThousandSeparator {
    public String thousandSeparator(int n) {
        if (n == 0)
            return "0";
        StringBuilder sb = new StringBuilder();
        int count = 0;
        while (n > 0) {
            int mod = n % 10;
            if (count == 3) {
                sb.append('.');
                count = 0;
            }
            sb.append(mod);
            n /= 10;
            count++;
        }
        return sb.reverse().toString();
    }
}