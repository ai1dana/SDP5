public class MotionSensor implements Device{
    private boolean isMotionDetected = false;
    private int timer = 0;


    @Override
    public void operate() {
        isMotionDetected =!isMotionDetected;
        if (isMotionDetected) {
            System.out.println("Motion detected! Triggering devices.");
        } else {
            System.out.println("NO motion detected.");
        }
    }

    @Override
    public String getStatus() {
        return isMotionDetected ? "ON" : "OFF";
    }


    @Override
    public void setTimer(int minutes) {
       timer = minutes;
       System.out.println("Monitor Sensor set to" + timer + "minutes");
    }

    @Override
    public void getscheduleOperation(String operation, String time) {
        System.out.println("Motion Sensor schedule to operat on" + time + "att" + operation);

    }

    @Override
    public void setParametr(String parametr, String value) {
        System.out.println("Montion Sensor parametr" + parametr + "set to" + value);
    }

    @Override
    public String getDetailedStatus() {
        return "Montion Sensor is" + (isMotionDetected ? "ON" : "OFF") + "Timer" + timer + "minutes";
    }
}
