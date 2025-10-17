public class SmartHomeFasade {

    private Device motionsensor;
    private Device smartLock;
    private Device smartdoor;
    private Device smartSocket;
    private Device light;


    public SmartHomeFasade(Device motionsensor, Device smartLock, Device smartdoor, Device smartSocket, Device light, Device thermostat, Device securitySystem, Device securityCamera) {
        this.motionsensor = motionsensor;
        this.smartLock = smartLock;
        this.smartdoor = smartdoor;
        this.smartSocket = smartSocket;
        this.light = light;
    }

     public void activateSecurityMode() {
        light.operate();
        motionsensor.operate();
        smartLock.operate();
        smartdoor.operate();
        System.out.println("Security mode activated!!!!!");
     }

     public void activateAwayMode() {
        light.operate();
        smartSocket.operate();
        System.out.println("Away mode activated!");
     }

     public void activateCustomMode(Device customDevice) {
        customDevice.operate();
         System.out.println("Custo, Mode activated.");

     }
}
