import java.util.*;

public class Merge {
    public static void main(String[] args) {

        ArrayList<String> books1 = new ArrayList<String>();
        books1.add("Crime and Punishment");
        books1.add("Brothers Karamazov");
        books1.add("Martin Eden");

        ArrayList<String> books2 = new ArrayList<String>();
        books2.add("War and Peace");
        books2.add("Crime and Punishment");
        books2.add("1984");

        ArrayList<String> merge = new ArrayList<String>();

        for (int i = 0; i < books1.size(); i++) {
            merge.add(books1.get(i));
        }

        for (int i = 0; i < books2.size(); i++) {
            merge.add(books2.get(i));
        }

        System.out.println(merge);

    }
}