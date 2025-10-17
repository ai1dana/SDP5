public class RemoteAccessDecorator extends DecoratorDevice {

    public RemoteAccessDecorator(Device decoratedDevice) {
        super(decoratedDevice);
    }

    @Override
    public void operate() {
        super.operate();
        System.out.println("Remote access: Device can be controlled remotely via the internet.");
    }
}
