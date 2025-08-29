package parcel_tracking.services;

import parcel_tracking.models.Parcel;
import parcel_tracking.models.Customer;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class ParcelService {
    private Map<String, Parcel> parcelMap = new HashMap<>();

    public void addParcel(String parcelId, String senderName, String receiverName, double weight, String status, LocalDate deliveryDate) {
        Customer sender = new Customer(senderName, "", "");
        Customer receiver = new Customer(receiverName, "", "");
        Parcel parcel = new Parcel(parcelId, sender, receiver, weight, status, deliveryDate);
        parcelMap.put(parcelId, parcel);
    }

    public Parcel getParcel(String parcelId) {
        return parcelMap.get(parcelId);
    }

    public boolean exists(String parcelId) {
        return parcelMap.containsKey(parcelId);
    }
}
