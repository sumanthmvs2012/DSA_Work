package Day_19;

public class Merge_two_Sorted_Lists
{
    public static void main(String[] args)
    {
        // Static Linked List input 1: 1 -> 2 -> 4
        Nodes head = new Nodes(1);
        head.next = new Nodes(2);
        head.next.next = new Nodes(4);


        // Static Linked List input 2: 1 -> 3 -> 4
        Nodes head2 = new Nodes(1);
        head2.next = new Nodes(3);
        head2.next.next = new Nodes(4);


        // Call solution
        sol_merge_two_sorted sol = new sol_merge_two_sorted();
        head = sol.merge_list(head, head2);

        // Print Linked List
        Nodes current = head;

        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

class Nodes
{
    public int val;
    Nodes next;
    Nodes() {}
    Nodes(int val)
    {
        this.val = val;
    }

    Nodes(int val, Nodes next)
    {
        this.val = val;
        this.next = next;
    }
}

class sol_merge_two_sorted
{
    public Nodes merge_list(Nodes list1, Nodes list2)
    {
        Nodes dummy = new Nodes(0);
        Nodes curr = dummy;

       while(list1 != null && list2 != null)
       {
           if(list1.val <= list2.val)
           {
             curr.next = list1;
             list1 = list1.next;
           }
           else
           {
             curr.next = list2;
             list2 = list2.next;
           }
           curr = curr.next;
       }

       if(list1 !=null)
       {
           curr.next = list1;
       }

       if(list2 != null)
       {
           curr.next = list2;
       }
        return dummy;
    }

}