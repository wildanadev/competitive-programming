import java.util.ArrayList;
import java.util.List;

/**
 * FindCommonCharacters
 */
public class FindCommonCharacters {
    public List<String> commonChars(String[] words) {
        List<String> ans = new ArrayList<>();
        List<int[]> freq = new ArrayList<>();
        for (String i : words) {
            int[] temp = new int[26];
            for (char j : i.toCharArray()) {
                temp[j - 'a']++;
            }
            freq.add(temp);
        }
        for (int i = 0; i < 26; i++) {
            boolean isCommon = true;
            int value = freq.get(0)[i];
            if (value == 0)
                continue;
            for (int j = 1; j < freq.size(); j++) {
                if (freq.get(j)[i] == 0) {
                    isCommon = false;
                    break;
                }
                value = Math.min(value, freq.get(j)[i]);
            }
            if (isCommon)
                for (int j = 0; j < value; j++)
                    ans.add(String.valueOf((char) ('a' + i)));
        }
        return ans;
    }
}