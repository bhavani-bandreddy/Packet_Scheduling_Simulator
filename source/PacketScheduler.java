import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
public class PacketScheduler {
    Queue<Packet> queue;
    int totalPacketsAdded = 0;
    int totalPacketsProcessed = 0;
    int totalBytesProcessed = 0;
    int totalWeightProcessed = 0;
    public PacketScheduler() {
        queue = new LinkedList<>();
    }
    // TO ADD PACKETS
    public void addPacket(Packet packet) {
        queue.add(packet);
        totalPacketsAdded++;
    }
    public void viewQueue() {
        if (queue.isEmpty()) {
            System.out.println("No packets in the queue.");
            return;
        }
        System.out.println("\nPackets Waiting...");
        for (Packet p : queue) {
            System.out.println(p);
        }
    }
    public void processWeightedRoundRobin() {  // Weighted Round Robin Scheduling

        if (queue.isEmpty()) {
            System.out.println("No packets available");
            return;
        }
        Packet p = queue.poll();
        System.out.println("\nProcessing Packet");
        System.out.println(p);

        // Give one service turn
        p.remainingWeight--;
        if (p.remainingWeight > 0) {
            System.out.println("Packet still requires "
                    + p.remainingWeight + " more turn(s).");

            queue.add(p);

        } else {
            totalPacketsProcessed++;
            totalBytesProcessed += p.size;
            totalWeightProcessed += p.weight;
            System.out.println("Packet completely processed and removed.");
            saveToLog(p);
        }
    }
    // TO SEARCHPACKET
    public void searchPacket(String packetId) {
        for (Packet p : queue) {
            if (p.packetId.equalsIgnoreCase(packetId)) {
                System.out.println("\nPacket Found");
                System.out.println(p);
                return;
            }
        }
        System.out.println("Packet not found.");
    }
    public void deletePacket(String packetId) {
        Packet deletePacket = null;
        for (Packet p : queue) {
            if (p.packetId.equalsIgnoreCase(packetId)) {
                deletePacket = p;
                break;
            }
        }
        if (deletePacket == null) {
            System.out.println("Packet not found.");
            return;
        }
        queue.remove(deletePacket);
        System.out.println("Packet deleted successfully.");
    }
    // Duplicate Packet Check
    public boolean packetExists(String packetId) {
        for (Packet p : queue) {
            if (p.packetId.equalsIgnoreCase(packetId))
                return true;
        }
        return false;
    }
    // Current status of packets
    public void showStatistics() {
        System.out.println("\nCurrent Status");
        System.out.println("Total Packets Added  : " + totalPacketsAdded);
        System.out.println("Packets Processed    : " + totalPacketsProcessed);
        System.out.println("Packets Waiting      : " + queue.size());
        System.out.println("Total Bytes Processed: " + totalBytesProcessed);
        if (totalPacketsProcessed > 0) {
            double avgSize =
                    (double) totalBytesProcessed / totalPacketsProcessed;

            double avgWeight =
                    (double) totalWeightProcessed / totalPacketsProcessed;

            System.out.printf("Average Packet Size  : %.2f bytes%n", avgSize);
            System.out.printf("Average Weight       : %.2f%n", avgWeight);
            System.out.println("Throughput           : "
                    + totalPacketsProcessed + " packets");
        }
    }
    public void saveToLog(Packet p) {
        try {
            FileWriter writer = new FileWriter("packet_log.txt", true);
            writer.write("Packet Processed \n");
            writer.write(p.toString() + "\n");
            writer.write("Scheduling Algorithm : Weighted Round Robin\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing log file.");
        }
    }
}