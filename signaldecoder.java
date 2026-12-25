
import java.util.Scanner;

public class signaldecoder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.println("Enter the corrupted transmission:");
        String message = sc.nextLine();

        // STAGE 1: STATIC CLEANER

        message = message.replace("#", "");
        message = message.replace("~", "");
        message = message.replace("@", "");
        message = message.replace("*", "");

        message = message.trim();

        while (message.contains("  ")) {
            message = message.replace("  ", " ");
        }

        // STAGE 2: TIME-ECHO DECODER

        while (message.contains("[")) {

            int start = message.indexOf("[");
            int end = message.indexOf("]");

            String word = message.substring(start + 1, end);

            String reversed = "";

            for (int i = word.length() - 1; i >= 0; i--) {
                reversed = reversed + word.charAt(i);
            }

            message = message.substring(0, start)
                    + reversed
                    + message.substring(end + 1);
        }

        // STAGE 3: COORDINATE EXTRACTOR

        String coordinates = "UNKNOWN";

        int locStart = message.indexOf("LOC{");

        if (locStart != -1) {

            int coordStart = locStart + 4;
            int coordEnd = message.indexOf("}", coordStart);

            if (coordEnd != -1) {
                coordinates = message.substring(coordStart, coordEnd);
            }
        }

        // STAGE 4: THREAT ANALYZER

        String upperMessage = message.toUpperCase();

        int urgentCount = 0;

        String[] keywords = {"WARNING", "PORTAL", "BREACH"};

        for (int i = 0; i < keywords.length; i++) {

            int position = 0;

            while ((position = upperMessage.indexOf(keywords[i], position)) != -1) {
                urgentCount++;
                position = position + keywords[i].length();
            }
        }

        // Find longest word

        String messageWithoutLoc = message;

        if (locStart != -1) {
            int locEnd = message.indexOf("}", locStart);

            if (locEnd != -1) {
                messageWithoutLoc = message.substring(0, locStart)
                        + message.substring(locEnd + 1);
            }
        }

        String[] words = messageWithoutLoc.split(" ");

        String longestWord = "";

        for (int i = 0; i < words.length; i++) {

            String cleanWord = "";

            for (int j = 0; j < words[i].length(); j++) {

                char ch = words[i].charAt(j);

                if ((ch >= 'A' && ch <= 'Z') ||
                    (ch >= 'a' && ch <= 'z')) {

                    cleanWord = cleanWord + ch;
                }
            }

            if (cleanWord.length() > longestWord.length()) {
                longestWord = cleanWord;
            }
        }

        // Determine Threat Level

        String threatLevel;

        if (urgentCount == 0) {
            threatLevel = "LOW";
        }
        else if (urgentCount <= 2) {
            threatLevel = "MEDIUM";
        }
        else {
            threatLevel = "HIGH";
        }

        // FINAL OUTPUT

        System.out.println("\n=== TEMPORAL SIGNAL BUREAU: DECODED REPORT ===");

        System.out.println("Decoded Message : " + message);
        System.out.println("Coordinates     : " + coordinates);
        System.out.println("Urgent Keywords : " + urgentCount);
        System.out.println("Longest Word    : " + longestWord +
                " (" + longestWord.length() + " letters)");
        System.out.println("Threat Level    : " + threatLevel);

        System.out.println("==============================================");

        sc.close();
    }
}
