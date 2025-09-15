interface Vehicle{
    void printVehicle();
}

class FourWheeler implements Vehicle{
    @Override
    public void printVehicle() {
        System.out.println("Four Wheeler");
    }
}

class TwoWheeler implements Vehicle{
    @Override
    public void printVehicle() {
        System.out.println("Two Wheeler");
    }
}

abstract class VehicleFactory{
    public abstract Vehicle createVehicle();

    public void PrintVh(){
        Vehicle vehicle = createVehicle();
        vehicle.printVehicle();
    }
}

class FourWheelFactory extends VehicleFactory{
    @Override
    public Vehicle createVehicle() {
        return new FourWheeler();
    }
}

class TwoWheelFactory extends VehicleFactory{
    @Override
    public Vehicle createVehicle() {
        return new TwoWheeler();
    }
}


public class factoryExample {
    public static void main(String[] args){
        VehicleFactory vehicleFw = new FourWheelFactory();
        vehicleFw.PrintVh();

        VehicleFactory vehicleTw = new TwoWheelFactory();
        vehicleTw.PrintVh();


    }
}
