import java.util.*;

public class sortedset {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> set = new TreeSet<>(); // Sorted Set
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
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter element: ");
                        String insert = sc.nextLine();
                        if (set.add(insert))
                            System.out.println("Inserted");
                        else
                            System.out.println("Duplicate!");
                        break;

                    case 2:
                        System.out.print("Enter element: ");
                        String del = sc.nextLine();
                        if (set.remove(del))
                            System.out.println("Deleted");
                        else
                            System.out.println("Not found");
                        break;

                    case 3:
                        System.out.print("Enter old value: ");
                        String oldVal = sc.nextLine();

                        if (set.contains(oldVal)) {
                            System.out.print("Enter new value: ");
                            String newVal = sc.nextLine();
                            set.remove(oldVal);
                            set.add(newVal);
                            System.out.println("Updated");
                        } else {
                            System.out.println("Not found");
                        }
                        break;

                    case 4:
                        System.out.println("Sorted Set: " + set);
                        break;

                    case 5:
                        System.out.println("Exit");
                        break;
                }

            } while (choice != 5);
        }

       
    }
