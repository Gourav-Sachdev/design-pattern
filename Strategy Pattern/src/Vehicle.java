import Interface.DriveStrategy;

public class Vehicle {

    DriveStrategy ds;

    Vehicle(DriveStrategy obj)
    {
        this.ds=obj;
    }

    public void drive()
    {
        ds.drive();
    }


}
