package House;

public class Kitchen {
    public void showAppliances() {
        String[] appliances = {"Refrigerator", "Microwave", "Oven", "Toaster"};

        System.out.println("Appliances in Kitchen:");
        for (String item : appliances) {
            System.out.println(item);
        }

        // Copy to another array
        String[] copiedAppliances = new String[appliances.length];
        System.arraycopy(appliances, 0, copiedAppliances, 0, appliances.length);

        System.out.println("\nCopied Appliances:");
        for (String item : copiedAppliances) {
            System.out.println(item);
        }
    }
}
