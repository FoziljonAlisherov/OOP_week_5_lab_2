public class Problem_2_TestSmartDevice {
    public static void main(String[]args) {
        // Create devices that exist independently (Aggregation)
        SmartDevice chiroq = new SmartDevice("ortel");
        SmartDevice phone = new SmartDevice("samsung");

        chiroq.powerOn();
        phone.powerOn();

        Hub<SmartDevice> smartHub = new Hub<>();


        System.out.println(chiroq);
        System.out.println(phone);

        smartHub.storeDevice(chiroq);
        smartHub.statusReport();

        SmartDevice retrievedDevice = smartHub.getDevice();
        System.out.println("Retrieved: " + retrievedDevice);

        chiroq.powerOff();
        System.out.println("Original chiroq after power off: " + chiroq);
        System.out.println("Device in hub reflects change: " + smartHub.getDevice());


        Hub<SmartDevice> tempHub = new Hub<>();
        tempHub.storeDevice(phone);
        tempHub = null;
        System.out.println("phone still exists: " + phone);
        phone.powerOn();
        System.out.println("phone can still be used: " + phone);
    }

    }

