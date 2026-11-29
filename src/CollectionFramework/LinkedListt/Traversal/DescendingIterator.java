package CollectionFramework.LinkedListt.Traversal;

import java.util.LinkedList;
import java.util.Iterator;

public class DescendingIterator{
    public static void main(String[] args) {

        // Create a LinkedList
        LinkedList<Integer> list = new LinkedList<>();

        // Add elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        // Create a Descending Iterator
        Iterator<Integer> it = list.descendingIterator();

        // Traverse the LinkedList in reverse order
        while (it.hasNext()) {

            // Get the previous element
            int num = it.next();

            // Print the element
            System.out.println(num);
        }
    }
}