abstract class EnergyResource{
    int SourceID;
    String SourceName;
    int EnergyGenerated;

    EnergyResource(int s,String sn,int en){
        SourceID = s;
        SourceName = sn;
        EnergyGenerated = en;
    }

    void display() {
        System.out.println("Source ID: " + SourceID);
        System.out.println("Source Name: " + SourceName);
        System.out.println("Energy Generated: " + EnergyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }

    abstract int calculateEfficiency();
    
}

class SolarEnergy extends EnergyResource{
    SolarEnergy(int s,String sn, int en){
        super(s,sn,en);
    }

    int calculateEfficiency(){
        return EnergyGenerated * 100/5000;
    }

}

class WindEnergy extends EnergyResource{
    WindEnergy(int s,String sn,int en){
        super(s,sn,en);
    }

    int calculateEfficiency(){
        return EnergyGenerated * 100/8000;
    }
}

class Main{
    public static void main(String[] args){
        EnergyResource e;
        e = new SolarEnergy(101,"Solar Pannel", 4000);
        System.out.println("Solar pannel details");
        e.display();

        e = new WindEnergy(102,"Wind Turbine",6000);
        System.out.println("Wind turbine details");
        e.display();
    }
}
