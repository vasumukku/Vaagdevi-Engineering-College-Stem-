import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList <String> playlist = new LinkedList<>();

        playlist.add("og song");
        playlist.addFirst("Bgm..");
        playlist.addLast("folk songs"); 
        playlist.add(1,"love songs..");

        System.out.println(playlist);


        System.out.println(playlist);
        System.out.println("First : " + playlist.getFirst());
        System.out.println("Last  : " + playlist.getLast());

        playlist.removeFirst();

        System.out.println(playlist);
        playlist.removeLast();
        
        System.out.println(playlist);
    }
}
