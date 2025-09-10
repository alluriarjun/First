import java.util.*;

public class HashDemo {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        // Write examples for set, get, remove, containsKey, containsValue, getOrDefault, entrySet, keySet, values
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");
        System.out.println("Map: " + map);
        System.out.println("Get key 2: " + map.get(2));
        System.out.println("Contains key 3: " + map.containsKey(3));
        System.out.println("Contains value 'Four': " + map.containsValue("Four"));
        System.out.println("Get key 4 or default: " + map.getOrDefault(4, "Default"));
        System.out.println("Entry set: " + map.entrySet());
        System.out.println("Key set: " + map.keySet());
        System.out.println("Values: " + map.values());
        map.remove(1);
        System.out.println("Map after removing key 1: " + map);
        for(Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // Write similar examples for HashSet
        Set<String> set = new HashSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Orange");
        System.out.println("Set: " + set);
        System.out.println("Contains 'Banana': " + set.contains("Banana"));
        set.remove("Apple");
        System.out.println("Set after removing 'Apple': " + set);
        for(String fruit : set) {
            System.out.println("Fruit: " + fruit);
        }



        // Write examples for Collections.sort(), Collections.reverse(), Collections.max(), Collections.min()
        // Collections is in java.util package
         List<Integer> list = Arrays.asList(5, 3, 8, 1, 2);
         Collections.sort(list);
         System.out.println("Sorted list: " + list);
         Collections.reverse(list);
         System.out.println("Reversed list: " + list);
         System.out.println("Max: " + Collections.max(list));
         System.out.println("Min: " + Collections.min(list));

         //Write Collections use case for HAsh and Set
            Set<String> namesSet = new HashSet<>(Arrays.asList("John", "Alice"));
            List<String> namesList = Arrays.asList("Bob", "Alice", "Eve");
            namesSet.addAll(namesList); // Merging list into set to remove duplicates
            System.out.println("Merged Set: " + namesSet);

         // Write examples for Comparable and Comparator
//            List<Employee> employees = Arrays.asList(
//                new Employee(3, "John"),
//                new Employee(1, "Alice"),
//                new Employee(2, "Bob")
//            );
//            Collections.sort(employees); // Sort by id using Comparable
//            System.out.println("Employees sorted by id: " + employees);
//            Collections.sort(employees, new EmployeeNameComparator()); // Sort by name using Comparator
//            System.out.println("Employees sorted by name: " + employees);

    }
}
