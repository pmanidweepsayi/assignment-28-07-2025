import House.Hall;
import House.Kitchen;

public class Main {
    public static void main(String[] args) {
        Hall hall = new Hall();
        hall.enterMessage();

        Kitchen kitchen = new Kitchen();
        kitchen.showAppliances();
    }
}
