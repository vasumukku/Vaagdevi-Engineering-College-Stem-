
import java.util.*; 

public class vote {
    public static void  main(String args[]){
        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter your age :");
            int age = sc.nextInt();

            if (age>=18){
                System.out.println("eligible for vote");
            }else{
                System.out.println("not eligible ...");
            }
        }
    }
}
