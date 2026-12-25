

public class Main {

    public static void main(String[] args) {

        ParkingBuilding parkingBuilding = new ParkingBuilding();

        Ticket ticket = new Ticket("y792jd", 1, 6, "AP 11 1092", VehicleType.BIKE, parkingBuilding);
        ticket.bookSlot();

        parkingBuilding.displayParkingBuilding();

        parkingBuilding.slotsAvailableInFloor(1);
        parkingBuilding.slotsAvailableInFloor(2);
       
    }

}

