public class BT4 {
    interface RemoteControl {
        void powerOn();

        default void checkBattery() {
            System.out.println("Pin on dinh!");
        }
    }

    public static void main(String[] args) {
        RemoteControl smartLight = () -> {
            System.out.println("Den da bat!");
        };

        smartLight.powerOn();
        smartLight.checkBattery();
    }
}
