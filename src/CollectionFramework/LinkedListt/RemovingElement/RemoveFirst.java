package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;
//

public class RemoveFirst {
    //The removeFirst() method removes the first element from a LinkedList.
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        // Adding elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Removing first element
        list.removeFirst();

        System.out.println(list);
    }
}