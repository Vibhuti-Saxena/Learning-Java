import java.util.*;

public class sortedmap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, String> map = new TreeMap<>(); // SortedMap
        int choice;

            do {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Insert");
                System.out.println("2. Delete");
                System.out.println("3. Update");
                System.out.println("4. Display");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter key (int): ");
                        int key = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter value: ");
                        String value = sc.nextLine();

                        map.put(key, value);
                        System.out.println("Inserted");
                        break;

                    case 2:
                        System.out.print("Enter key to delete: ");
                        int delKey = sc.nextInt();

                        if (map.containsKey(delKey)) {
                            map.remove(delKey);
                            System.out.println("Deleted");
                        } else {
                            System.out.println("Key not found");
                        }
                        break;

                    case 3:
                        System.out.print("Enter key to update: ");
                        int upKey = sc.nextInt();
                        sc.nextLine();

                        if (map.containsKey(upKey)) {
                            System.out.print("Enter new value: ");
                            String newVal = sc.nextLine();
                            map.put(upKey, newVal); // update
                            System.out.println("Updated");
                        } else {
                            System.out.println("Key not found");
                        }
                        break;

                    case 4:
                        System.out.println("SortedMap: " + map);
                        break;

                    case 5:
                        System.out.println("Exit");
                        break;
                }

            } while (choice != 5);
        }
    }