package CollectionFramework.LinkedListt.Traversal;

import java.util.LinkedList;
import java.util.ListIterator;
// remove method in listIterator

public class pracques4 {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Creating ListIterator
        ListIterator<Integer> itr = list.listIterator();

        itr.next();
        itr.next();

        // Removing last returned element
        itr.remove();

        System.out.println(list);

        //First next() returns 10.

        //Second next() returns 20.

        //Now remove() removes 20 because it was the last element returned.

        // Important rule: You cannot call remove() twice consecutively without another next() or previous() call. Otherwise, Java throws IllegalStateException.
    }
}