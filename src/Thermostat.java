public class Thermostat implements Device{
    private int temperature = 22;
    private int timer = 0;


    @Override
    public void operate() {
        System.out.println("Thermostat set to " + temperature + "C");
    }

    @Override
    public String getStatus() {
        return "Thermosat is set to" + temperature + "C";
    }

    @Override
    public void setTimer(int time) {
        this.timer = time;
        System.out.println("Thermostat timer set to " + time + "minutes");
    }


    @Override
    public void setParametr(String parametr, String value) {
        if(parametr.equalsIgnoreCase("temperature")) {
            this.temperature = Integer.parseInt(value);
            System.out.println("Thermostat temperature set to " + this.temperature + "C");
        } else {
            System.out.println("Unknown parametr" + parametr);
        }
    }


    @Override
    public String getDetailedStatus() {
        return "Thermostat details: Temperature = " +  temperature + "C, Timer = " + timer + "minutes";
    }


    @Override
    public void getscheduleOperation(String operation, String time) {
        System.out.println("Scheduke operation " + operation + "at" + time);
    }

}
