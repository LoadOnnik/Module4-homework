class Bus implements IVehicle{
    private int dveri;
    private int vmest;

    public Bus(int dveri, int vmest){
        this.dveri = dveri;
        this.vmest = vmest;
    }

    @Override
    public void Drive() {
        System.out.println("Автобус едет");
    }

    @Override
    public void Refuel() {
        System.out.println("Автобус заправляется");
    }
}

class BusFactory extends VehicleFactory{
    private int dveri;
    private int vmest;

    public BusFactory(int dveri, int vmest){
        this.dveri = dveri;
        this.vmest = vmest;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Bus(dveri, vmest);
    }
}
