import java.util.*;

public class Sis {
    public  static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Name :");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number");
        int rollnumber = sc.nextInt();

        System.out.print("Enter marks in java :");
        int java = sc.nextInt();


        System.out.print("Enter marks in python :");
        int python = sc.nextInt();


        System.out.print("Enter marks in dbms :");
        int dbms = sc.nextInt();

        System.out.println("Name :"+name);

        System.out.println("Roll no :"+rollnumber);

        int sum = java+python+dbms;

        System.out.println("Total :" + sum);

        System.out.println("Average :"+sum/3); 


    }
}
