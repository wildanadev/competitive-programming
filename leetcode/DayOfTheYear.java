/**
 * DayOfTheYear
 */
public class DayOfTheYear {
    public int dayOfYear(String date) {
        int ans = 0;
        String[] calendar = date.split("-");
        int year = Integer.parseInt(calendar[0]);
        int month = Integer.parseInt(calendar[1]);
        int day = Integer.parseInt(calendar[2]);
        boolean isLeapYear = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
        int[] dayOfMonth = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

        if (isLeapYear)
            dayOfMonth[1] = 29;
        for (int i = 0; i < month - 1; i++)
            ans += dayOfMonth[i];

        ans += day;

        return ans;
    }
}