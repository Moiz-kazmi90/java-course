import java.util.Random;

public class vowels {
    public static void main(String[] args) {
        // Array of capital consonants (vowels excluded)
        char[] consonants = {
                'B', 'C', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'M', 'N',
                'P', 'Q', 'R', 'S', 'T', 'V', 'W', 'X', 'Y', 'Z'
        };
        Random rand = new Random();
        // Define how many characters to generate
        int length = 10;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int index = rand.nextInt(consonants.length);
            result.append(consonants[index]);
        }
        // Output
        System.out.println("Random consonant sequence: " +
                result.toString());
    }
}