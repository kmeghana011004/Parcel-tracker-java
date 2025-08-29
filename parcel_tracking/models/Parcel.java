package parcel_tracking.models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Parcel {
    private String parcelId;
    private Customer sender;
    private Customer receiver;
    private double weight;
    private String status;
    private LocalDate deliveryDate;
    private List<String> statusLog;

    public Parcel(String parcelId, Customer sender, Customer receiver, double weight, String status, LocalDate deliveryDate) {
        this.parcelId = parcelId;
        this.sender = sender;
        this.receiver = receiver;
        this.weight = weight;
        this.status = status;
        this.deliveryDate = deliveryDate;
        this.statusLog = new ArrayList<>();
        this.statusLog.add("Status set to: " + status);
    }

    public String getParcelId() {
        return parcelId;
    }

    public Customer getSender() {
        return sender;
    }

    public Customer getReceiver() {
        return receiver;
    }

    public double getWeight() {
        return weight;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public List<String> getStatusLog() {
        return statusLog;
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
        this.statusLog.add("Status updated to: " + newStatus);
    }
}
