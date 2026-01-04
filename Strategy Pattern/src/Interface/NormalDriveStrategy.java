package Interface;

public class NormalDriveStrategy implements  DriveStrategy{

    @Override
    public void drive()
    {
        System.out.println("THis is a normal drive....");
    }
}
