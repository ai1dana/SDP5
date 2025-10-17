
public class Main {
    public static void main (String[] args) {

      Device motionSensor = new MotionSensor();
      Device smartLock = new SmartLock();
      Device smartdoor = new SmartDoor();
      Device smartSocket = new SmartSocket();
      Device light = new Light();
      Device securityCamera = new SecurityCamera();
      Device securitySystem = new SecuritySystem();
      Device thermostat =  new Thermostat();



      light = new VoiceControlDecorator(light);
      light = new RemoteAccessDecorator(light);
      securitySystem = new RemoteAccessDecorator(securitySystem);
      light = new BulbChangeDecorator(light);


      SmartHomeFacade facade = new SmartHomeFacade(motionSensor, smartLock, smartdoor, smartSocket, light, thermostat, securitySystem, securityCamera);


      facade.activateAwayMode();
      facade.activateSecurityMode();

    }
}