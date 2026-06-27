
package collections;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {

        // 1. Create ArrayList
        ArrayList<String> list = new ArrayList<>();

        // 2. add(E element)
        list.add("Java");
        list.add("Python");
        list.add("C++");

        System.out.println("After add(): " + list);

        // 3. add(index, element)
        list.add(1, "JavaScript");
        System.out.println("After add(index, element): " + list);

        // 4. get(index)
        System.out.println("Element at index 2: " + list.get(2));

        // 5. set(index, element)
        list.set(2, "Spring Boot");
        System.out.println("After set(): " + list);

        // 6. contains(element)
        System.out.println("Contains Java? " + list.contains("Java"));

        // 7. indexOf(element)
        System.out.println("Index of Java: " + list.indexOf("Java"));

        // 8. size()
        System.out.println("Size: " + list.size());

        // 9. remove(index)
        list.remove(1);
        System.out.println("After remove(index): " + list);

        // 10. remove(object)
        list.remove("C++");
        System.out.println("After remove(object): " + list);

        // 11. isEmpty()
        System.out.println("Is Empty? " + list.isEmpty());

        // 12. add more elements
        list.add("React");
        list.add("Angular");
        list.add("NodeJS");

        System.out.println("Updated List: " + list);

        // 13. sort()
        Collections.sort(list);
        System.out.println("Sorted List: " + list);

        // 14. forEach loop
        System.out.println("Using for-each loop:");
        for(String tech : list){
            System.out.println(tech);
        }

        // 15. clear()
        list.clear();
        System.out.println("After clear(): " + list);

        // 16. isEmpty() again
        System.out.println("Is Empty? " + list.isEmpty());
    }
}
