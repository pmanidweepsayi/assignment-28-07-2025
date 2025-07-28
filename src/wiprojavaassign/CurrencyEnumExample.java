package wiprojavaassign;

public class CurrencyEnumExample {

    // Enum for six types of paper currency
    enum Currency {
        TEN, TWENTY, FIFTY, HUNDRED, TWO_HUNDRED, FIVE_HUNDRED
    }

    public static void main(String[] args) {
        // Loop through enum values and print
        for (Currency c : Currency.values()) {
            System.out.println("Currency: " + c);
            describeCurrency(c);
            System.out.println();
        }
    }

    // Method with switch-case to describe each currency
    static void describeCurrency(Currency c) {
        switch (c) {
            case TEN:
                System.out.println("₹10 note - Brown color, commonly used for change.");
                break;
            case TWENTY:
                System.out.println("₹20 note - Yellow-green color, newly redesigned.");
                break;
            case FIFTY:
                System.out.println("₹50 note - Fluorescent blue, moderate denomination.");
                break;
            case HUNDRED:
                System.out.println("₹100 note - Lavender color, widely accepted and used.");
                break;
            case TWO_HUNDRED:
                System.out.println("₹200 note - Bright yellow, introduced recently.");
                break;
            case FIVE_HUNDRED:
                System.out.println("₹500 note - Stone grey, high denomination.");
                break;
            default:
                System.out.println("Unknown currency");
        }
    }
}
