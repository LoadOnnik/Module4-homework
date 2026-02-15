abstract class VehicleFactory {
    abstract IVehicle CreateVehicle();
}
class CarFactory extends VehicleFactory{
    private final String marka;
    private final String model;
    private final String fuel;

    public CarFactory(String marka, String model, String fuel) {
        this.marka = marka;
        this.model = model;
        this.fuel = fuel;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Car(marka, model, fuel);
    }
}
class MotorcycleFactory extends VehicleFactory{

    private String type;
    private double V_dvig;

    public MotorcycleFactory(String type, double V_dvig) {
        this.type = type;
        this.V_dvig = V_dvig;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Motorcycle(type, V_dvig);
    }
}
class TruckFactory extends VehicleFactory{

    private double gruz;
    private double osy;

    public TruckFactory(double gruz, double osy) {
        this.gruz = gruz;
        this.osy = osy;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Truck(gruz, osy);
    }
}
