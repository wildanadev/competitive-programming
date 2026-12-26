import java.util.ArrayList;
import java.util.List;

/**
 * ToggleLightBulbs
 */
public class ToggleLightBulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        boolean[] toggleLightBulbs = new boolean[101];
        for (int i = 0; i < bulbs.size(); i++)
            toggleLightBulbs[bulbs.get(i)] = !toggleLightBulbs[bulbs.get(i)];
        for (int i = 1; i <= 100; i++)
            if (toggleLightBulbs[i])
                ans.add(i);
        return ans;
    } 
}