public class SmartSocket implements Device{
    private boolean isOn = false;

    @Override
    public void operate() {
        isOn =! isOn;
        if (isOn) {
            System.out.println("SmartSocket turned on.");
        } else {
            System.out.println("SmartSoocket turned off.");
        }
    }

    @Override
    public String getStatus() {
        return isOn ? "ON" : "OFF";
    }

    @Override
    public void setTimer(int minutes) {
        System.out.println("Smart socket timer set to " + minutes + "minutse");
    }

    @Override
    public void getscheduleOperation(String operation, String time) {
        System.out.println("Smart socket operate on" + time + "at" + operation);
    }

    @Override
    public void setParametr(String parametr, String value) {
        System.out.println("Smart sockett " + parametr + "set to" + value);
    }

    @Override
    public String getDetailedStatus() {
        return "Smart socket is" + (isOn ? "ON" : "OFF");
    }
}
