package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;

public class IsEmpty {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println(list.isEmpty());

        // Removing all elements
        list.clear();

        System.out.println(list.isEmpty());
    }
    //2. isEmpty()
    //The isEmpty() method checks whether a LinkedList contains any elements.
    //- Returns true if the list is empty.
    //- Returns false if the list contains elements.
}