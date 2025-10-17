public class TempSensorDecorator extends DecoratorDevice{

    public TempSensorDecorator(Device decoratedDevice) {
        super(decoratedDevice);

    }

    @Override
    public void operate() {
        super.operate();
        System.out.println("Temperature sensor enabled.");
    }
}
