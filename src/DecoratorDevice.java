public class DecoratorDevice implements Device {
    protected Device decoratedDevice;

    public DecoratorDevice(Device device) {
        this.decoratedDevice = device;
    }

    @Override
    public void operate() {
        decoratedDevice.operate();
    }

    @Override
    public String getStatus() {
        return decoratedDevice.getStatus();
    }

    @Override
    public void setTimer(int minutes) {
        decoratedDevice.setTimer(minutes);
    }

    @Override
    public void getscheduleOperation(String operation, String time) {
        decoratedDevice.getscheduleOperation(operation, time);
    }

    @Override
    public void setParametr(String parametr, String value) {
        decoratedDevice.setParametr(parametr,value);
    }

    @Override
    public String getDetailedStatus() {
        return decoratedDevice.getDetailedStatus();
    }
}
