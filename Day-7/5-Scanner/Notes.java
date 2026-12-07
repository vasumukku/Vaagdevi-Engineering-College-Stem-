
import java.util.*;
public class Notes {
    public  static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        System.out.print("enter your fav amount :");
        int amount = sc.nextInt();

    int find_500_notes = amount / 500;
    int  remaing_amount = amount-(500*find_500_notes);


        int find_200_notes = remaing_amount / 200;
    remaing_amount = remaing_amount-(200*find_200_notes);

    int find_100_notes = remaing_amount / 100;
        remaing_amount = remaing_amount-(100*find_100_notes);

    int find_50_notes = remaing_amount / 50;
    remaing_amount = remaing_amount-(50*find_50_notes);


    int find_20_notes = remaing_amount / 20;
    remaing_amount = remaing_amount-(20*find_20_notes);


    int find_10_notes = remaing_amount / 10;
    remaing_amount = remaing_amount-(10*find_10_notes);


    System.out.println("500 notes : " + find_500_notes);
    System.out.println("200 notes : " + find_200_notes);
    System.out.println("100 notes : " + find_100_notes);
    System.out.println("50 notes : " + find_50_notes);
    System.out.println("20 notes : " + find_20_notes);
    System.out.println("10 notes : " + find_10_notes);
    System.out.println("Remaining amount : " + remaing_amount);
    }
}
