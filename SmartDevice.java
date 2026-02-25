public class SmartDevice {
    private String brand;
    private boolean isPowerOn;

    public SmartDevice(String brand) {
        this.brand = brand;
        this.isPowerOn = false; // Default to off
    }

    public String getBrand() {
        return brand;
    }

    public boolean isPowerOn() {
        return isPowerOn;
    }

    public void powerOn() {
        this.isPowerOn = true;
    }

    public void powerOff() {
        this.isPowerOn = false;
    }
    @Override
    public String toString() {
        return "SmartDevice [Brand: " + brand + ", Power: " + (isPowerOn ? "ON" : "OFF") + "]";
    }


}