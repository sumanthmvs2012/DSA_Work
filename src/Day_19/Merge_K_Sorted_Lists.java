package Day_19;

public class Merge_K_Sorted_Lists
{
    public static void main(String[] args)
    {
         // Sample input: 3 sorted linked lists
        // List 0: 1 -> 4 -> 5
        Nodes list0 = new Nodes(1, new Nodes(4, new Nodes(5)));
        // List 1: 1 -> 3 -> 4
        Nodes list1 = new Nodes(1, new Nodes(3, new Nodes(4)));
        // List 2: 2 -> 6
        Nodes list2 = new Nodes(2, new Nodes(6));

        Nodes[] lists = new Nodes[] { list0, list1, list2 };

        sol_merge_sorted solver = new sol_merge_sorted();
        Nodes mergedHead = solver.merge_list(lists);


        Nodes current = mergedHead;

        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }
}

class Node
{
    public int val;
    Node next;
    Node() {}
    Node(int val)
    {
        this.val = val;
    }

    Node(int val, Node next)
    {
        this.val = val;
        this.next = next;
    }
}

class sol_merge_sorted
{
    public Nodes merge_list(Nodes[] lists)
    {
      if(lists == null || lists.length==0)
      {
       return null;
      }
      else
      {
          Nodes result = lists[0];
          for(int i=1;i<lists.length;i++)
          {
               result = merge(result, lists[i]);
          }
          return result;
      }
    }

    private Nodes merge(Nodes list1, Nodes list2)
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