package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;

public class contains {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println(list.contains(20));
        System.out.println(list.contains(50));
    }
    //The contains() method checks whether a particular element exists in a LinkedList.
    //- Returns true if the element exists.
    //- Returns false if the element does not exist.

}