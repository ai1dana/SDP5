public class SmartLock implements Device{
    private boolean islocked = true;

    @Override
    public void operate() {
        islocked =! islocked;
        if (islocked) {
            System.out.println("SmartLock locked.");
        } else {
            System.out.println("SmartLock unlocked.");
        }
    }


    @Override
    public String getStatus() {
        return islocked ? "LOCKED" : "UNLOCKED";
    }

    @Override
    public void setTimer(int minutes) {
        System.out.println("Smart lock timer set to" + minutes + "minutes");
    }

    @Override
    public void getscheduleOperation(String operation, String time) {
        System.out.println("Smart lock schedule to lock/unlock on" + time + "at" + operation);
    }

    @Override
    public void setParametr(String parametr, String value) {
        System.out.println("Smart lock" + parametr + "set to" + value);
    }

    @Override
    public String getDetailedStatus() {
        return "Smart lock" + (islocked ? "LOCkED" : "UNLOCKED");
    }
}
