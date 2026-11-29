package CollectionFramework.LinkedListt.Traversal;

import java.util.LinkedList;
import java.util.ListIterator;

public class Basic4 {
    public static void main(String[] args) {

        // Create a LinkedList
        LinkedList<Integer> list = new LinkedList<>();

        // Add elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        // Create a ListIterator
        ListIterator<Integer> it = list.listIterator();

        // Forward traversal
        System.out.println("Forward Traversal:");

        while (it.hasNext()) {

            // Get the next element
            int num = it.next();

            // Print the element
            System.out.println(num);
        }

        // Backward traversal
        System.out.println("Backward Traversal:");

        while (it.hasPrevious()) {

            // Get the previous element
            int num = it.previous();

            // Print the element
            System.out.println(num);
        }
    }
}