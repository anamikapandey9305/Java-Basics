package CollectionFramework.LinkedListt.Traversal;
import java.util.LinkedList;
import java.util.ListIterator;

public class Pracques1 {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);


        //creating a ListIterator

        ListIterator<Integer> itr = list.listIterator();

        System.out.println(itr.next());  // It returns 10.Cursor moves after 10.
        System.out.println(itr.next());  //It returns 20 .Cursor moves after 20.
        System.out.println(itr.previous()); //Now the cursor moves one step backward.It returns 20
    }
}
