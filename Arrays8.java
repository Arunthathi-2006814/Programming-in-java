import java.util.Arrays;

class Event {
    String eventName;

    Event(String eventName) {
        this.eventName = eventName;
    }

    public String toString() {
        return eventName;
    }
}

public class Arrays8 {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity cannot be smaller than current capacity");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] current = {
            new Event("Login"),
            new Event("Payment"),
            new Event("Logout")
        };

        Event[] expanded = growQueue(current, 6);

        System.out.println("Original Queue: " + Arrays.toString(current));

        System.out.println("Expanded Queue: " + Arrays.toString(expanded));

        System.out.println("New Capacity: " + expanded.length);
    }
}