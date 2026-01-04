import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Subject{

    private final  List<Observer> observers=new ArrayList<>();
    private float  temprature;

    @Override
    public void registerObserver(Observer o){
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o){
        observers.remove(o);
    }

    // Notify all the observers in list
    @Override
    public void notifyObservers()
    {
        for(Observer ob:observers)
        {
            ob.update(temprature);
        }
    }

    public void setTemprature(float newTemprature)
    {
        this.temprature=newTemprature;
        notifyObservers();
    }


}