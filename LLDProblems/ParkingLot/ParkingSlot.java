

public class ParkingSlot {

    private int slotId;
    private ParkingStatus parkingStatus;
    private VehicleType vehicleType;
    private ParkingFloor parkingFloor;

    public ParkingSlot(int slotId){
        this.parkingStatus = ParkingStatus.NOT_OCCUPIED;
        this.slotId = slotId;
    }

    public int getSlotId(){
        return slotId;
    }

    public ParkingStatus getParkingStatus(){
        return parkingStatus;
    }

    public void setParkingStatus(ParkingStatus status){
        parkingStatus = status;
    }


    public void bookSlot(Ticket ticket){
       
    }

}


