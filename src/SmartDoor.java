public class SmartDoor implements Device {
    private boolean isOpen = false;
    private int timer = 0;

    @Override
    public void operate() {
        isOpen =! isOpen;
        if (isOpen) {
            System.out.println("Smart door openned.");
        } else {
            System.out.println("SmartDoor closed.");
        }
    }

    @Override
    public String getStatus() {
        return isOpen ? "Smart door is open " : "Smart dooor is closed";
    }

    @Override
    public void setTimer(int time) {
        this.timer = time;
        System.out.println("Smart door timer set to " + this.timer + "minutes");
    }

    @Override
    public void setParametr(String parametr, String value) {
        if("open".equalsIgnoreCase(parametr)) {
            isOpen = Boolean.parseBoolean(value);
            System.out.println("Smart door open status set to " + isOpen);
        } else {
            System.out.println("Unknown parametr: " + parametr);
        }
    }


    @Override
    public String getDetailedStatus() {
        return "Smart door details:" + (isOpen ? "OPEN " : "CLOSE") + "Timer = " + timer + "minutes";
    }

    @Override
    public void getscheduleOperation(String operation, String time) {
        System.out.println("Schedule operation: " + operation + "at " + time);
    }
}
