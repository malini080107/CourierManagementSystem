package model;

public class Courier {
    private int id;
    private String senderName;
    private String receiverName;
    private String receiverAddress;
    private double weight;
    private String status;
    private String date;

    public Courier(int id, String senderName, String receiverName, String receiverAddress, double weight, String status, String date) {
        this.id = id;
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.receiverAddress = receiverAddress;
        this.weight = weight;
        this.status = status;
        this.date = date;
    }

    public int getId() { return id; }
    public String getSenderName() { return senderName; }
    public String getReceiverName() { return receiverName; }
    public String getReceiverAddress() { return receiverAddress; }
    public double getWeight() { return weight; }
    public String getStatus() { return status; }
    public String getDate() { return date; }
}