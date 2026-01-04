package sumDigits;

import java.util.Arrays;

public class SumModule {
    private final int number;

    // Construtor
    public SumModule(int number) {
        this.number = number;
    }

    public int sumDigits() {
        String numberText = Integer.toString(number);
        int sumResult = 0;
        for (int i = 0; i < numberText.length(); i++) {
            char letter = numberText.charAt(i);
            sumResult += Character.getNumericValue(letter);
        }
        return sumResult;
    }

    public String digitsAsString() {
        char[] listChar = Integer.toString(number).toCharArray();
        String listLetters = Arrays.toString(listChar);
        String formattedDigits = listLetters.substring(1, listLetters.length()-1);

        return formattedDigits;
    }
}