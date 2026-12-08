package videoexamples.module12classes;

import java.text.NumberFormat;

public class FormattingDecimals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        NumberFormat moneyFmt = NumberFormat.getCurrencyInstance();
        
        double value = 52.26 * 1000000.0;
        
        // No formatting
        System.out.println("value (plain): " + value);
        
        // Use NumberFormat
        System.out.println("value (formatter): " + moneyFmt.format(value));

        // Format 2 decimal places using printf
        System.out.printf("value (printf): %.2f", value);

	}

}
