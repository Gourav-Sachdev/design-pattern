import Interface.NormalDriveStrategy;
public class PassengerVehcle extends Vehicle{

    PassengerVehcle()
    {
        super(new NormalDriveStrategy());
    }
    
}
