package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;

//The removeLast() method removes the last element from a LinkedList.

public class RemoveLast {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        // Adding elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Removing last element
        list.removeLast();

        System.out.println(list);
    }
}