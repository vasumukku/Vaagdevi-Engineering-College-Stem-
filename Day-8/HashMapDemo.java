import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Vasu");
        students.put(102, "Ravi");
        students.put(103, "John");

        System.out.println("Original Map:");
        System.out.println(students);

        System.out.println("Student 101: "
                + students.get(101));

        System.out.println("Contains Key 102: "
                + students.containsKey(102));

        System.out.println("Contains Value John: "
                + students.containsValue("John"));

        System.out.println("Size: "
                + students.size());

        students.remove(102);

        System.out.println("After Remove:");
        System.out.println(students);
    }
}