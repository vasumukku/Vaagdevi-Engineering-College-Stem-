import java.util.*;

public class nestedloop {
    public static void main(String args[]){
      Scanner obj = new Scanner(System.in);

      System.out.print("please enter starting table number : ");
      int m = obj.nextInt();

    System.out.print("please enter ending table number : ");

      int n = obj.nextInt();

    for(int i=m ; i<=n;i++){  
        System.out.println( i +" -->Table printing");;
        for (int j=1;j<=10;j++){ 
                System.out.println(i+"x"+j+"="+(i*j));
        }
    }


    
    }
}
