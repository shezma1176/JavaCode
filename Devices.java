class Device {
    String deviceName;
    
    Device(String deviceName) {
        this.deviceName = deviceName;
        
    }
    
    void sendNotification() {
        System.out.println("Notification sent from " + deviceName);
        
    }
    
}

class SmartDevice extends Device {
    
    SmartDevice(String deviceName) {
        super(deviceName);
        
    }
    
    void sendNotification() {
        System.out.println("Smart notification sent from " + deviceName);
        
    }
    
}

public class Devices {
    public static void main(String[] args) {
        Device d1 = new Device("Basic Sensor");
        SmartDevice d2 = new SmartDevice("Smart Watch");
        
        d1.sendNotification();
        
        d2.sendNotification();
        
    }

}
