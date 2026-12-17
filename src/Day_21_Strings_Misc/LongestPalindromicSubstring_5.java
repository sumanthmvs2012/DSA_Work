package Day_21_Strings_Misc;

public class LongestPalindromicSubstring_5
{
    public static void main(String[] args)
    {
        String s = "babad";
        Sol_LongestPalindromicSubstring_5 sol = new Sol_LongestPalindromicSubstring_5();
        String result = sol.longestPalindrome(s);
        System.out.println("Result: " + result);
    }
}

class Sol_LongestPalindromicSubstring_5
{
    public  String longestPalindrome(String s)
    {
        if (s.length() <= 1)
            return s;

        String LPS = "";
        for(int i=1;i<s.length();i++)
        {
            //odd length
            int low = i;
            int high = i;

            while(s.charAt(low) == s.charAt(high))
            {
                low--;
                high++;

                if (low == -1 || high == s.length()) break;
            }

            String pallindrome = s.substring(low+1, high);
            if(pallindrome.length() > LPS.length())
            {
                LPS = pallindrome;
            }

            //even length
            low = i-1;
            high = i;
            while(s.charAt(low) == s.charAt(high))
            {
                low--;
                high++;

                if (low == -1 || high == s.length())
                    break;
            }

            pallindrome = s.substring(low+1, high);
            if(pallindrome.length() > LPS.length())
            {
                LPS = pallindrome;
            }
        }
        //System.out.println("odd: " + LPS);
        return LPS;
    }
}