package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;

public class PollFirst {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        // Adding elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Removing first element
        System.out.println("Removed element: " + list.pollFirst());

        // Printing updated LinkedList
        System.out.println("Updated list: " + list);
    }
}