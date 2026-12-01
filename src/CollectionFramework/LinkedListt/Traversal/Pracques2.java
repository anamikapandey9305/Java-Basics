package CollectionFramework.LinkedListt.Traversal;
import java.util.LinkedList;
import java.util.ListIterator;

// Set method in listIteraotr

//Now write a program using ListIterator:
//1. Create a LinkedList containing 10, 20, 30.
//2. Create a ListIterator.
//3. Call next() two times.
//4. Use set(25) to update the last returned element.
//5. Print the LinkedList

public class Pracques2 {
    public static void main(String args[]) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        ListIterator<Integer> itr = list.listIterator();
        // moving cursor forward two times
        itr.next(); // returns 10
        itr.next(); // returns 20

       // updating  the last returned eleement
        itr.set(25); // set(25) replaces the last returned element (20) with 25.

        // Printing updated LinkedList

        System.out.println(list);
       // Important: set() does not add a new element. It updates an existing element.




    }
}
