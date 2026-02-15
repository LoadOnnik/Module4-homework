interface IVehicle {
    void Drive();
    void Refuel();
}

class Car implements IVehicle {
    private String marka;
    private String model;
    private String fuel;

    public Car(String marka, String model, String fuel) {
        this.marka = marka;
        this.model = model;
        this.fuel = fuel;
    }

    @Override
    public void Drive() {
        System.out.println("Машина едет");
    }

    @Override
    public void Refuel() {
        System.out.println("Машина заправляется");
    }
}

class Motorcycle implements IVehicle {
    private String type;
    private double V_dvig;

    public Motorcycle(String type, double v_dvig) {
        this.type = type;
        V_dvig = v_dvig;
    }

    @Override
    public void Drive() {
        System.out.println("Мотоцикл едет");
    }

    @Override
    public void Refuel() {
        System.out.println("Мотоцикл заправляется");
    }
}

class Truck implements IVehicle {
    private double gruz;
    private double osy;

    public Truck(double gruz, double osy) {
        this.gruz = gruz;
        this.osy = osy;
    }

    @Override
    public void Drive() {
        System.out.println("Фура едет");
    }

    @Override
    public void Refuel() {
        System.out.println("Фура заправляется");
    }
}