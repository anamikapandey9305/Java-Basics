package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;

public class PollLast {
    //The pollLast() method removes and returns the last element of a LinkedList.
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        // Adding elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Removing last element
        System.out.println("Removed element: " + list.pollLast());

        // Printing updated list
        System.out.println("Updated list: " + list);
    }
}