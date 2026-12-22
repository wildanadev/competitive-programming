import java.util.ArrayList;
import java.util.List;

/**
 * MinimumDeletionsForAtMostKDistinctCharacters
 */
public class MinimumDeletionsForAtMostKDistinctCharacters {
    public int minDeletion(String s, int k) {
        int[] ch = new int[26];
        List<Integer> col = new ArrayList<Integer>();

        for (char i : s.toCharArray())
            ch[i - 'a']++;

        for (int i : ch) {
            if (i > 0)
                col.add(i);
        }

        if (col.size() <= k)
            return 0;

        col.sort(null);

        int ans = 0;
        int times = col.size() - k;

        for (int i = 0; i < times; i++)
            ans += col.get(i);

        return ans;
    }
}