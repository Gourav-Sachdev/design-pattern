import Interface.SportsDriveStrategy;

public class SportyVehicle extends Vehicle{

    SportyVehicle()
        {
            super(new SportsDriveStrategy());
        }
}
