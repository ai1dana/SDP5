public class Light implements Device{
    private boolean isOn = false;
    private int brightness = 100;
    private int timer = 0;


    @Override
    public void operate() {
        isOn =! isOn;
        System.out.println("Light is" + (isOn ? "ON" : "OFF"));
    }


    @Override
    public String getStatus() {
        return isOn ? "ON" : "OFF";
    }

    @Override
    public void setParametr(String parametr, String value) {
        if (parametr.equals("brightness")) {
            brightness = Integer.parseInt(value);
            System.out.println("Brightness set to" + brightness);

        }
    }

    @Override
    public String getDetailedStatus() {
        return "Light is" + (isOn ? "ON" : "OFF") + "Brightness:" + brightness;
    }

    public void operate(boolean powerOn, int level) {
        isOn = powerOn;
        brightness = level;
        System.out.println("Light is " + (isOn ? "ON" : "OFF") + "Brightness" + brightness);
    }

    @Override
    public void setTimer(int timer) {
        this.timer = timer;
        System.out.println("Timer set to" + timer + "minutes" );
    }

    @Override
    public void getscheduleOperation(String operation, String time) {
        System.out.println("Light schedule to operate on" + time + "at" + operation);
    }


}
