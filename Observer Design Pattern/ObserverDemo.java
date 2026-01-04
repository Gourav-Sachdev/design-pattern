public class ObserverDemo {

    public static void main(String [] args)
    {
        WeatherStation station=new WeatherStation();
        Observer phone =new PhoneDisplay();

        station.registerObserver(phone);
        station.setTemprature(25.0f);
    }
}
