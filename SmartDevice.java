import java.util.ArrayList;
import java.util.List;

// ======================= ABSTRACT BASE CLASS =======================
abstract class SmartDevice {

    private int deviceId;
    private String deviceName;
    private int batteryLife;
    private String connectivity;

    public SmartDevice(int deviceId, String deviceName, int batteryLife, String connectivity) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.batteryLife = batteryLife;
        this.connectivity = connectivity;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void showStatus() {
        System.out.println(
                "ID: " + deviceId +
                        ", Name: " + deviceName +
                        ", Battery: " + batteryLife + "%" +
                        ", Connectivity: " + connectivity
        );
    }

    // Abstraction
    public abstract void executeCommand(String command);
}

// ======================= SMARTPHONE =======================
class Smartphone extends SmartDevice {

    private long phoneNumber;

    public Smartphone(int deviceId, String deviceName, int batteryLife,
                      String connectivity, long phoneNumber) {
        super(deviceId, deviceName, batteryLife, connectivity);
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void executeCommand(String command) {
        if (command.toLowerCase().contains("call")) {
            System.out.println(getDeviceName() + ": Calling " + phoneNumber);
        } else if (command.toLowerCase().contains("message")) {
            System.out.println(getDeviceName() + ": Sending message to " + phoneNumber);
        } else {
            System.out.println(getDeviceName() + ": Command not supported");
        }
    }
}

// ======================= SMARTWATCH =======================
class Smartwatch extends SmartDevice {

    private int heartRateMonitor = 72;

    public Smartwatch(int deviceId, String deviceName, int batteryLife,
                      String connectivity) {
        super(deviceId, deviceName, batteryLife, connectivity);
    }

    @Override
    public void executeCommand(String command) {
        if (command.toLowerCase().contains("heart")) {
            System.out.println(getDeviceName() +
                    ": Heart Rate = " + heartRateMonitor + " bpm");
        } else if (command.toLowerCase().contains("alarm")) {
            System.out.println(getDeviceName() + ": Alarm set successfully");
        } else {
            System.out.println(getDeviceName() + ": Command not supported");
        }
    }
}

// ======================= SMART SPEAKER =======================
class SmartSpeaker extends SmartDevice {

    private String voiceAssistantName;

    public SmartSpeaker(int deviceId, String deviceName, int batteryLife,
                        String connectivity, String voiceAssistantName) {
        super(deviceId, deviceName, batteryLife, connectivity);
        this.voiceAssistantName = voiceAssistantName;
    }

    @Override
    public void executeCommand(String command) {
        if (command.toLowerCase().contains("music")) {
            System.out.println(getDeviceName() +
                    ": Playing music using " + voiceAssistantName);
        } else {
            System.out.println(getDeviceName() + ": Command not supported");
        }
    }
}

// ======================= SMART HOME =======================
class SmartHome {

    private List<SmartDevice> devices = new ArrayList<>();

    public void addDevice(SmartDevice device) {
        devices.add(device);
    }

    public void showAllDeviceStatus() {
        System.out.println("\n--- Smart Home Device Status ---");
        for (SmartDevice device : devices) {
            device.showStatus();
        }
    }

    public void broadcastCommand(String command) {
        System.out.println("\n--- Broadcasting Command: " + command + " ---");
        for (SmartDevice device : devices) {
            device.executeCommand(command);
        }
    }
}

// ======================= MAIN CLASS ======================
class SmartHomeDemo {

    public static void main(String[] args) {

        SmartHome home = new SmartHome();

        // Devices as per given scenario
        Smartphone phone = new Smartphone(
                1, "iPhone", 80, "Wi-Fi", 1234567890L
        );

        Smartwatch watch = new Smartwatch(
                2, "Apple Watch", 50, "Bluetooth"
        );

        SmartSpeaker speaker = new SmartSpeaker(
                3, "Amazon Echo", 100, "Wi-Fi", "Alexa"
        );

        // Add devices
        home.addDevice(phone);
        home.addDevice(watch);
        home.addDevice(speaker);

        // Display status
        home.showAllDeviceStatus();

        // Execute commands
        home.broadcastCommand("Make a call to 1234567890");
        home.broadcastCommand("Display heart rate");
        home.broadcastCommand("Play music");
    }
}
