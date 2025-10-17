public class BulbChangeDecorator extends DecoratorDevice {

    public BulbChangeDecorator(Device decoratedDevice) {
        super(decoratedDevice);
    }

    @Override
    public void operate() {
        super.operate();
        System.out.println("Lamp has been changed to a new one");
    }

    public void changeBulb(String newBulbType) {
        System.out.println("Lamp change to:" + newBulbType);
    }
}
