
public class ParkingFloor {

    private int floorNumber;
    private int slotNumber;
    private int noOfSlotsAvailable;

    public ParkingSlot[] parkingSlots = new ParkingSlot[10];

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public ParkingSlot[] getParkingSlots() {
        return parkingSlots;
    }

    public ParkingFloor() {
        for (int i = 0; i < parkingSlots.length; i++) {
            parkingSlots[i] = new ParkingSlot(i);
        }
    }

    public void bookingSlot(int parkingSlotId) {
        if (parkingSlotId >= 0 && parkingSlotId < parkingSlots.length) {
            if (parkingSlots[parkingSlotId].getParkingStatus() == ParkingStatus.NOT_OCCUPIED) {
                System.out.println("Seat Occupied");
                parkingSlots[parkingSlotId].setParkingStatus(ParkingStatus.OCCUPIED);
            }
        }
    }

    public void findAvailableSlots() {
        int count = 0;
        for (int i = 0; i < parkingSlots.length; i++) {
            if (parkingSlots[i].getParkingStatus() == ParkingStatus.NOT_OCCUPIED) {
                count++;
            }
        }
        System.out.println(count);
    }
}
