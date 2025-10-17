public class SyncWithDeviceDecorator extends DecoratorDevice {


    public SyncWithDeviceDecorator(Device decpratedDevice) {
        super(decpratedDevice);
    }

    @Override
    public void operate() {
        super.operate();
        System.out.println("Device synchronized with other devices.");
    }
}
