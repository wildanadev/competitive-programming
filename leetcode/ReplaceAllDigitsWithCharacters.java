/**
 * ReplaceAllDigitsWithCharacters
 */
public class ReplaceAllDigitsWithCharacters {
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++)
            ans.append(i % 2 != 0 ? (char) (s.charAt(i - 1) + (s.charAt(i) - '0')) : s.charAt(i));
        return ans.toString();
    }
}