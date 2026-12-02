
package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;
import java.util.ArrayList;

public class RemainingMethods {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // 1. get(index) - get element using index
        System.out.println(list.get(1));

        // 2. getFirst() - get first element
        System.out.println(list.getFirst());

        // 3. getLast() - get last element
        System.out.println(list.getLast());

        // 4. set(index, value) - update element
        list.set(1, 25);
        System.out.println(list);

        // 5. offer(element) - add element at the end
        list.offer(50);
        System.out.println(list);

        // 6. offerFirst(element) - add at beginning
        list.offerFirst(5);
        System.out.println(list);

        // 7. offerLast(element) - add at end
        list.offerLast(60);
        System.out.println(list);

        // 8. peek() - view first element
        System.out.println(list.peek());

        // 9. peekFirst() - view first element
        System.out.println(list.peekFirst());

        // 10. peekLast() - view last element
        System.out.println(list.peekLast());

        // 11. addAll() - add another collection
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(70);
        numbers.add(80);

        list.addAll(numbers);
        System.out.println(list);

        // 12. element() - retrieve first element
        System.out.println(list.element());

        // 13. push() - add element at beginning
        list.push(1);
        System.out.println(list);

        // 14. pop() - remove and return first element
        System.out.println(list.pop());
        System.out.println(list);
    }
}
