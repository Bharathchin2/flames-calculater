import java.util.Scanner;

public class flames {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("--- FLAMES Calculator ---");

            // 1. Get two names
            System.out.print("Enter the first name: ");
            String name1 = scanner.nextLine();
            System.out.print("Enter the second name: ");
            String name2 = scanner.nextLine();

            // 2. Normalize names (remove spaces, convert to uppercase)
            String n1 = name1.toUpperCase().replaceAll("\\s", "");
            String n2 = name2.toUpperCase().replaceAll("\\s", "");

            // 3. Count common letters
            int[] freq1 = new int[26];
            int[] freq2 = new int[26];

            for (char c : n1.toCharArray()) {
                freq1[c - 'A']++;
            }
            for (char c : n2.toCharArray()) {
                freq2[c - 'A']++;
            }

            int commonCount = 0;
            for (int i = 0; i < 26; i++) {
                commonCount += Math.min(freq1[i], freq2[i]);
            }

            // 4. Calculate the final FLAMES count
            int totalLength = n1.length() + n2.length();
            int flamesCount = totalLength - (2 * commonCount);

            // Handle edge case where names are identical or have no unique letters
            if (flamesCount <= 0) {
                System.out.println("The names are identical or have no unique letters. Cannot calculate FLAMES.");
                return;
            }

            // 5. Perform the FLAMES logic
            StringBuilder flames = new StringBuilder("FLAMES");
            int currentIndex = 0;

            while (flames.length() > 1) {
                // Find the index to remove
                currentIndex = (currentIndex + flamesCount - 1) % flames.length();
                
                // Remove the character at that index
                flames.deleteCharAt(currentIndex);
            }

            // 6. Display the result
            char resultChar = flames.charAt(0);
            String relationship = "";

            switch (resultChar) {
                case 'F':
                    relationship = "Friends 🧑‍🤝‍🧑";
                    break;
                case 'L':
                    relationship = "Lovers ❤️";
                    break;
                case 'A':
                    relationship = "Affectionate 🥰";
                    break;
                case 'M':
                    relationship = "Marriage 💍";
                    break;
                case 'E':
                    relationship = "Enemies 😠";
                    break;
                case 'S':
                    relationship = "Siblings 👨‍👩‍👧‍👦";
                    break;
            }

            System.out.println("\n--- Result ---");
            System.out.println("Your relationship is: " + relationship);

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}