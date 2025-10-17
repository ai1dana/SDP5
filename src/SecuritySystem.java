public class SecuritySystem implements Device {
    private boolean isActivated;
    private int timer = 0;

    @Override
    public void operate() {
        isActivated =! isActivated;
        if(isActivated) {
            System.out.println("Security System activated.");
        } else {
            System.out.println("Security system deactivated.");
        }
    }

    @Override
    public void setTimer(int timer) {
        this.timer = timer;
        System.out.println("Security system timer set to " + this.timer + "minutes");
    }

    @Override
    public String getStatus() {
        return isActivated ? "Security System Active" : "Security system Inactive";
    }


    @Override
    public void setParametr(String parametr, String value) {
        if (parametr.equalsIgnoreCase("active")) {
            isActivated = Boolean.parseBoolean(value);
            System.out.println("Security system activation set to" + isActivated );
        } else {
            System.out.println("Unknown parametr" + parametr);
        }
    }


    @Override
    public String getDetailedStatus() {
        return "Security system details: Activated " + isActivated + "Timer = " + timer + "minutes" ;
    }


    @Override
    public void getscheduleOperation(String operation, String time) {
        System.out.println("Schedule security operation:" + operation + "at" + time );
    }
}
