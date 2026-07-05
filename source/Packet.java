public class Packet {
    String packetId;
    String source;
    String destination;
    int priority;
    int size;
    int weight;
    int remainingWeight;
    public Packet(String packetId,String source,String destination,int priority,int size,int weight) {
        this.packetId = packetId;
        this.source = source;
        this.destination = destination;
        this.priority = priority;
        this.size = size;
        this.weight = weight;
        this.remainingWeight = weight;
    }
    @Override
    public String toString() {
        return "\nPacket ID          : " + packetId +
               "\nSource Router      : " + source +
               "\nDestination Router : " + destination +
               "\nPriority           : " + priority +
               "\nPacket Size        : " + size + " bytes" +
               "\nWeight             : " + weight +
               "\nRemaining Turns    : " + remainingWeight;
    }
}