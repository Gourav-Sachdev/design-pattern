// 4. Concrete Observers
class PhoneDisplay implements Observer {
    private float currentTemp;

    @Override
    public void update(float temperature) {
        this.currentTemp = temperature;
        System.out.println("Phone display updated: " + currentTemp + "°C");
    }
}