
import java.util.*;
public class Grade {
    public  static void main(String args []){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your marks ...");
        int marks = sc.nextInt();

        if(marks >=90){
            System.out.println("Grade A");
        }else if (marks>=75 && marks<=85) {
           System.out.println("Grade B") ;
        }else if (marks>=60 && marks<=74) {
           System.out.println("Grade c") ;
        }else{
            System.out.println("Fail.");
        }
    }
}
