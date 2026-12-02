package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;

public class IndexOF {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);
        list.add(40);

        // First occurrence of 20
        System.out.println(list.indexOf(20));

        // Last occurrence of 20
        System.out.println(list.lastIndexOf(20));

        // Element not present
        System.out.println(list.indexOf(50));
    }
}