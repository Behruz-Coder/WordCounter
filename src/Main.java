import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Matn kiriting:");
        String text = sc.nextLine().toLowerCase();

        String[] words = text.split("\\s+");
        HashMap<String, Integer> countMap = new HashMap<>();

        for(String w : words) {
            countMap.put(w, countMap.getOrDefault(w, 0) + 1);
        }

        System.out.println("So‘zlar soni: " + words.length);
        System.out.println("Har bir so‘z ishlatilishi:");
        countMap.forEach((k,v) -> System.out.println(k + ": " + v));
    }
}