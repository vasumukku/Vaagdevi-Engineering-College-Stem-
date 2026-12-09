// What is HashSet?

// A HashSet is a collection that stores unique values only.

//HashSet is a collection class that stores unique elements and
//  does not allow duplicate values. 

// It does not maintain insertion order and does not support indexing.


// Rules of HashSet
// 1. No Duplicates
// 2. No Index
// 3. Order is Not Guaranteed


import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {

        HashSet<String> names = new HashSet<>();

        names.add("Vasu");
        names.add("Ravi");
        names.add("John");
        names.add("Vasu");

        System.out.println("Original Set:");
        System.out.println(names);

        System.out.println("Size: " + names.size());

        System.out.println("Contains Ravi: "
                + names.contains("Ravi"));

        names.remove("John");

        System.out.println("After Removing John:");
        System.out.println(names);
    }
}