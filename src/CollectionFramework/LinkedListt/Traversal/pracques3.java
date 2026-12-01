package CollectionFramework.LinkedListt.Traversal;

import java.util.LinkedList;
import java.util.ListIterator;
//add mehod in listIterator

public class pracques3 {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        // Creating ListIterator
        ListIterator<Integer> itr = list.listIterator();

        itr.next(); //returns 10
        //Cursor moves after 10.

        // Adding new element
        itr.add(15); //  15 is inserted at the cursor position.

        System.out.println(list);
    }
}