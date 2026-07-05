import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        PacketScheduler scheduler = new PacketScheduler();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Track your packets here");
            System.out.println("1. Add Packet");
            System.out.println("2. View Queue");
            System.out.println("3. Process Packet");
            System.out.println("4. Search Packet");
            System.out.println("5. Delete Packet");
            System.out.println("6. Show Statistics");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Packet ID: ");
                    String id = sc.next();
                    if (scheduler.packetExists(id)) {
                        System.out.println("Packet ID already exists.");
                        break;
                    }
                    System.out.print("Enter Source Router: ");
                    String source = sc.next();
                    System.out.print("Enter Destination Router: ");
                    String destination = sc.next();
                    System.out.print("Enter Priority (1-10): ");
                    int priority = sc.nextInt();
                    if (priority < 1 || priority > 10) {
                        System.out.println("Invalid Priority.");
                        break;
                    }
                    System.out.print("Enter Packet Size (bytes): ");
                    int size = sc.nextInt();
                    if (size <= 0) {
                        System.out.println("Invalid Packet Size.");
                        break;
                    }
                    System.out.print("Enter Packet Weight (1-5): ");
                    int weight = sc.nextInt();
                    if (weight < 1 || weight > 5) {
                        System.out.println("Invalid Weight.");
                        break;
                    }
                    Packet packet = new Packet(id, source, destination,
                            priority, size, weight);
                            scheduler.addPacket(packet);
                            System.out.println("Packet added successfully.");
                            break;
                case 2:
                    scheduler.viewQueue();
                    break;
                case 3:
                    scheduler.processWeightedRoundRobin();
                    break;
                case 4:
                    System.out.print("Enter Packet ID: ");
                    scheduler.searchPacket(sc.next());
                    break;
                case 5:
                    System.out.print("Enter Packet ID: ");
                    scheduler.deletePacket(sc.next());
                    break;
                case 6:
                    scheduler.showStatistics();
                    break;
                case 7:
                    System.out.println("Exiting");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}