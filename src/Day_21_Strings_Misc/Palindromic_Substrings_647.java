package Day_21_Strings_Misc;

public class Palindromic_Substrings_647
{
    public static void main(String[] args)
    {
        String s = "abbac";
        Sol_Palindromic_Substrings_647 sol = new Sol_Palindromic_Substrings_647();
        int result = sol.countSubstrings(s);
        System.out.println("Result: " + result);
    }
}

class Sol_Palindromic_Substrings_647
{
    public int countSubstrings(String s)
    {
        int count = 0;

        for(int i=0;i<s.length();i++)
        {
            //odd length
            count += countPallindrome(s, i, i);

            //even length
            count += countPallindrome(s, i, i+1);

        }


        return count;
    }

    private int countPallindrome(String substr, int left, int right)
    {
        int count = 0;

        while(left>=0 && right < substr.length() && substr.charAt(left) == substr.charAt(right))
        {
            count++;
            left--;
            right++;
        }

        return count;
    }

}