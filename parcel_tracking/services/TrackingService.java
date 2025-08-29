package parcel_tracking.services;

import parcel_tracking.models.Parcel;
import parcel_tracking.exceptions.InvalidParcelStatusException;

public class TrackingService {
    public void updateStatus(Parcel parcel, String newStatus) throws InvalidParcelStatusException {
        if (!newStatus.equals("Registered") && !newStatus.equals("In Transit") && !newStatus.equals("Delivered") && !newStatus.equals("Cancelled")) {
            throw new InvalidParcelStatusException("Invalid status: " + newStatus);
        }
        parcel.updateStatus(newStatus);
    }
}
