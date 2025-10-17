public class VoiceControlDecorator extends DecoratorDevice {

    public VoiceControlDecorator(Device decoretedDevice) {
        super(decoretedDevice);
    }

    @Override
    public void operate() {
        super.operate();
        System.out.println("Voice Control: Device operated by voice");
    }
}
