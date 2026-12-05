/**
 * ReplaceAllToAvoidConsecutiveRepeatingCharacters
 */
public class ReplaceAllToAvoidConsecutiveRepeatingCharacters {
  public String modifyString(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == '?') {
                int left = 0, right = 0;
                if (i == 0)
                    left = -1;
                else
                    left = sb.charAt(i - 1) - 'a';
                if (i == sb.length() - 1)
                    right = -1;
                else
                    right = sb.charAt(i + 1) - 'a';
                int value = 0;
                for (int j = 0; j < 26; j++) {
                    if (j != left && j != right) {
                        value = j;
                        break;
                    }
                }
                sb.setCharAt(i, (char) ('a' + value));
            }
        }
        return sb.toString();
    }
}