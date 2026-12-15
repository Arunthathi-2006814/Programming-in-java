import java.util.Arrays;
import java.util.List;

public class Arrays10 {

    // Reset all roster positions
    public static void resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
    }

    public static void main(String[] args) {

        String[] roster = {"Manager", "Developer", "Tester", "Designer"};

        // Reset roster
        resetShiftRoster(roster, "OPEN");

        System.out.println("Reset Roster: " + Arrays.toString(roster));

        // Create fixed-size list
        List<String> rosterList = Arrays.asList(roster);

        // Modify an existing element
        rosterList.set(1, "Developer");

        System.out.println("Modified List: " + rosterList);

        // Check whether original array is updated
        System.out.println("Updated Array: " + Arrays.toString(roster));

        // Test add operation
        try {
            rosterList.add("Manager");
        } catch (UnsupportedOperationException e) {
            System.out.println("Add operation is not supported!");
        }
    }
}