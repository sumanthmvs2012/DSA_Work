package Day_18;

public class Find_Duplicate_Number
{
    public static void main(String[] args)
    {
        int[] nums = {2,6,4,1,3,1,5};
        Sol_findDuplicate sol = new Sol_findDuplicate();
        System.out.println("Result: "+ sol.findDuplicate(nums));
    }
}

class Sol_findDuplicate
{
    public int findDuplicate(int[] nums)
    {
        int slow = 0;
        int fast = 0;
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        }
        while (slow != fast);

        slow = 0;
        while(slow != fast)
        {
            slow = nums[slow];
            fast = nums[fast];
        }
       return slow;
    }
}