import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList <String> students = new ArrayList<>();
        
        students.add("vasuuuu");
        students.add("monkey");
        students.add("Dog");

       

        System.out.println(students); 

        System.out.print("After updating array :");
        students.set(1,"Husky");
        System.out.println(students); 

        System.out.println("using for each looop: ");

        for(String s: students){
            System.out.println(s);
        }

        System.out.println("using for looop: ");

        for (int i=0;i<students.size();i++){
            System.out.println(students.get(i)); 
        }


        students.remove("Dog");              // remove by value
        students.remove(0);                     // remove by index

        System.out.println("contains    : " + students.contains("Suresh"));
        System.out.println("indexOf     : " + students.indexOf("Husky"));


        System.out.println("isEmpty     : " + students.isEmpty());
        students.clear();
        System.out.println("After clear : " + students);
    }

}
