/**
 * DeleteColumnsToMakeSorted
 */
public class DeleteColumnsToMakeSorted {
    public int minDeletionSize(String[] strs) {
        int ans = 0;
        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);
            boolean isDelete = false;
            for (int j = 0; j < strs.length; j++) {
                if (c > strs[j].charAt(i)) {
                    isDelete = true;
                    break;
                }
                c = strs[j].charAt(i);
            }
            if (isDelete)
                ans++;
        }
        return ans;
    }
}