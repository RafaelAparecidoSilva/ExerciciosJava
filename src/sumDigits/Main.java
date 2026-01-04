package sumDigits;
import sumDigits.SumModule;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        SumModule digitsObj = new SumModule(589);
        int results = digitsObj.sumDigits();
        String formattedDigits = digitsObj.digitsAsString();
        System.out.println("Result of adding the numbers: " + formattedDigits + ".\n" + results);
    }
}

