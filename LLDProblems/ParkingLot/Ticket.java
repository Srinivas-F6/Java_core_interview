



public class Ticket {

    private String ticketId;
    private int parkingFloor;
    private int parkingSlotNumber;
    private String vehicleNumber;
    private VehicleType vehicleType;
    private ParkingSlot parkingSlot;
    private ParkingBuilding parkingBuilding;

    public Ticket(String ticketId, int parkingFloor, int parkingSlotNumber, String vehicleNumber, VehicleType vehicleType,
         ParkingBuilding parkingBuilding){
        this.ticketId = ticketId;
        this.parkingFloor = parkingFloor;
        this.parkingSlotNumber = parkingSlotNumber;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingBuilding = parkingBuilding;
    }

    public int getParkingFloor(){
        return parkingFloor;
    }

    public int getParkingSlotNumber(){
        return parkingSlotNumber;
    }


    // Methods

    public void bookSlot(){
        parkingBuilding.bookingSlot(parkingFloor,parkingSlotNumber);
    }



}
