
public class ParkingBuilding {

    public ParkingFloor[] parkingFloors = new ParkingFloor[5];

    public ParkingBuilding() {

        for (int i = 0; i < parkingFloors.length; i++) {
            parkingFloors[i] = new ParkingFloor();
            parkingFloors[i].setFloorNumber(i);
        }
    }

    public void displayParkingBuilding() {
        for (int i = 0; i < parkingFloors.length; i++) {
            ParkingFloor parkingFloor = parkingFloors[i];

            for (ParkingSlot parkingSlot : parkingFloor.getParkingSlots()) {
                System.out.print(parkingSlot.getParkingStatus() + " ");
            }
            System.out.println();
        }
    }

    // Methods
    public void bookingSlot(int floorId, int parkingSlotId) {
        if (floorId >= 0 && floorId < parkingFloors.length) {
            ParkingFloor parkingFloor = parkingFloors[floorId];
            parkingFloor.bookingSlot(parkingSlotId);
        }
    }

    public void slotsAvailableInFloor(int floorId) {
        if (floorId >= 0 && floorId < parkingFloors.length) {
            ParkingFloor parkingFloor = parkingFloors[floorId];
            parkingFloor.findAvailableSlots();
        }
    }

}
