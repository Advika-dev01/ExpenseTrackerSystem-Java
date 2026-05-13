import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ExpenseTrackerSystem8 {
    public static void main(String[] args) {

        ArrayList<Integer> userIds = new ArrayList<>();
        userIds.add(101);
        userIds.add(102);
        userIds.add(103);
        userIds.add(105);
        userIds.add(104);
        userIds.add(102);

        System.out.println("Original User IDs:");   // Display original list
        System.out.println(userIds);

        Set<Integer> uniqueUsers = new HashSet<>(userIds);   // Convert List to Set to remove duplicates

        System.out.println("\nUnique User IDs:");   // Display unique users
        System.out.println(uniqueUsers);
        System.out.println("\nTotal Unique Visitors: " + uniqueUsers.size());

        // Count duplicate entries
        int duplicateCount = userIds.size() - uniqueUsers.size();
        System.out.println("Duplicate Entries Count: " + duplicateCount);
    }
}