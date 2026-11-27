import java.util.Scanner;
public class Main {
    public static String capitalize(String lower_case_word) {
        if (lower_case_word.length() == 0) {
            return lower_case_word;          
        }
        char first = Character.toUpperCase(lower_case_word.charAt(0));
        String rest = lower_case_word.substring(1);
        return first + rest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a line");
        String line = sc.nextLine();         
        String[] words = line.split(" ");   
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            result.append(capitalize(words[i]));
            if (i < words.length - 1) {      
                result.append(" ");
            }
        }

        System.out.println(result);
    }
}