package strings;

public class MostFrequentChar {
     static void main(String[] args) {
        String str = "VANSHS";

        // Step 1: Create frequency array
        int []freq = new int[256];

        // Step 2: Count frequency of each character
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            freq[ch]++;
        }

        // Step 3: Find maximum frequency
        int max = 0;
        char maxChar = ' ';

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (freq[ch] > max) {
                max = freq[ch];
                maxChar = ch;
            }
        }

        // Step 4: Print result
        System.out.println("Most frequent character: " + maxChar);
        System.out.println("Frequency: " + max);
    }
}

