public class SmartHomeFacade {

    private Device motionsensor;
    private Device smartLock;
    private Device smartdoor;
    private Device smartSocket;
    private Device light;
    private Device securitysystem;
    private Device securitycamera;
    private Device thermostat;


    public SmartHomeFacade(Device motionsensor, Device smartLock, Device smartdoor, Device smartSocket, Device light, Device securitySystem, Device securityCamera,Device thermostat) {
        this.motionsensor = motionsensor;
        this.smartLock = smartLock;
        this.smartdoor = smartdoor;
        this.smartSocket = smartSocket;
        this.light = light;
        this.securitysystem = securitySystem;
        this.securitycamera = securityCamera;
        this.thermostat = thermostat;
    }

     public void activateSecurityMode() {
        light.operate();
        motionsensor.operate();
        smartLock.operate();
        smartdoor.operate();
        securitysystem.operate();
        securitycamera.operate();
        System.out.println("Security mode activated!!!!!");
     }

     public void activateAwayMode() {
        light.operate();
        smartSocket.operate();
        thermostat.operate();
        securitycamera.operate();
        securitysystem.operate();
        smartdoor.operate();
        smartLock.operate();
        smartSocket.operate();
        System.out.println("Away mode activated!");
     }

     public void activateCustomMode(Device customDevice) {
        customDevice.operate();
         System.out.println("Custo, Mode activated.");

     }


     public void setDeviceParameter(String devicetype, String parametr, String value) {
        switch (devicetype.toLowerCase()) {
            case "light":
                light.setParametr(parametr,value);
                break;
            case "securitysystem":
                securitysystem.setParametr(parametr,value);
                break;
            case "thermostat":
                thermostat.setParametr(parametr, value);
                break;
            default:
                System.out.println("Unknown parametr:" + devicetype);
        }
     }
}
