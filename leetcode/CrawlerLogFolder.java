/**
 * CrawlerLogFolder
 */
public class CrawlerLogFolder {
    public int minOperations(String[] logs) {
        int ans = 0;
        for(String i : logs) {
            if(i.equals("./")) continue;
            else if (i.equals("../")) ans = Math.max(0, ans-1);
            else ans++;
        }
        return ans;
    }
}