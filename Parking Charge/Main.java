interface ParkingCharge{
    int calculateCharge();
    void displayParkingDetails();
}
class VehicleParking{
    String VehicleNumber;
    String VehicleType;
    int ParkingHours;

    VehicleParking(String vn, String vt, int p) {
        VehicleNumber = vn;
        VehicleType = vt;
        ParkingHours = p;
    }

    public void displayParkingDetails(ParkingCharge p){
        System.out.println("Vehicle Number: "+VehicleNumber);
        System.out.println("Vehicle Type: "+ VehicleType);
        System.out.println("Parking Hours: "+ParkingHours);
        System.out.println("Parking Charge: "+ p.calculateCharge());
    }

}

class TwoWheeler extends VehicleParking implements ParkingCharge{
    TwoWheeler(String vn,int p){
        super(vn,"Two wheeler",p);
    }
    @Override 
    public int calculateCharge(){
        if(ParkingHours <= 2){
            return ParkingHours*20;
        }
        else{
            return 20*2 + (ParkingHours-2)*10;
        }
    }
    @Override 
    public void displayParkingDetails(){
        super.displayParkingDetails(this);
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge{
    FourWheeler(String vn,int p){
        super(vn,"Four wheeler",p);
    }
    @Override 
    public int calculateCharge(){
        if(ParkingHours <= 2){
            return ParkingHours*50;
        }
        else{
            return 50*2 + (ParkingHours-2)*30;
        }
    }
    @Override 
    public void displayParkingDetails(){
        super.displayParkingDetails(this);
    }
}

class Main{
    public static void main(String[] args){
        ParkingCharge p;
        p = new TwoWheeler("HR06GB6364", 4);
        p.displayParkingDetails();
        System.out.println();
        p = new FourWheeler("HR06GB5555",5);
        p.displayParkingDetails();
    }
}