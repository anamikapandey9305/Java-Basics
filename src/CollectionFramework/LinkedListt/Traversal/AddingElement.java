package CollectionFramework.LinkedListt.Traversal;

import java.util.LinkedList;
import java.util.ListIterator;

public class AddingElement {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        ListIterator<Integer> it = list.listIterator();

        while (it.hasNext()) {

            int num = it.next();

            if (num == 20) {
                it.add(25); // Insert 25 after 20
            }

            //add() kaise work karta hai?
            //Jab next() se 20 milta hai, Iterator cursor 20 ke baad hota hai.
            //
            //it.add(25) us cursor position par 25 insert karta hai.
        }

        System.out.println("Inserting 25 after 20: " + list);
    }
}