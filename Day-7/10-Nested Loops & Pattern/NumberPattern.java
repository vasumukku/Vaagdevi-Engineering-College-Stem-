public class NumberPattern {

    public static void main(String[] args) {

        for(int i = 1; i <= 5; i++) { 
            int spaces = 5-i;
            String number ="";
            for(int j = 1; j <= i; j++) {
                number =number+"  "+j ;
            }

            String indent = "";
            for (int k = 0; k < spaces; k++) {
                indent += " ";
            }
            System.out.println(indent + number);
        }
    }
}