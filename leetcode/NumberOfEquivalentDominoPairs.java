import java.util.HashMap;
import java.util.List;

/**
 * NumberOfEquivalentDominoPairs
 */
public class NumberOfEquivalentDominoPairs {
    public int numEquivDominoPairs(int[][] dominoes) {
        int ans = 0;
        HashMap<List<Integer>, Integer> map = new HashMap<>();
        for (int i = 0; i < dominoes.length; i++) {
            int angkaKecil = Math.min(dominoes[i][0], dominoes[i][1]);
            int angkaBesar = Math.max(dominoes[i][0], dominoes[i][1]);
            List<Integer> key = List.of(angkaKecil, angkaBesar);
            map.put(key, map.getOrDefault(key, 0) + 1);
        }
        for (int i : map.values())
            ans += (i * (i - 1) / 2);
        return ans;
    }
}