public class SecurityCamera implements Device{
    private  boolean isActive = false;
    private int timer = 0;


    @Override
    public void operate() {
        isActive =! isActive;
        if(isActive) {
            System.out.println("Security camera is now monitoring.");
        } else {
            System.out.println("Security camera is off.");
        }
    }


    @Override
    public void setTimer(int timer) {
        this.timer = timer;
        System.out.println("Security camera time set to " + this.timer + "minutes");
    }


    @Override
    public String getDetailedStatus() {
        return "Securoty camera status: Active " + isActive + ", Timer = " + timer + "minutes" ;
    }


    @Override
    public void setParametr(String parametr, String value) {
        if(parametr.equalsIgnoreCase("active")) {
            isActive = Boolean.parseBoolean(value);
            System.out.println("Security camera active status set to " + isActive);
        } else {
            System.out.println("Unknow parametr:" + parametr);
        }
    }

    @Override
    public void getscheduleOperation(String operation, String time) {
        System.out.println("Schedule operation: " + operation + "at" + time);
    }

    @Override
    public String getStatus() {
        return isActive ? "Security camera is active " : "Security camera is inactive";
    }
}
