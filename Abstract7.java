abstract class Device {

    final String deviceId;

    
    Device(String deviceId) {
        this.deviceId = deviceId;
    }

    
    static void identifyDevice(String id) {
        System.out.println("Device Identification: " + id);
    }

   
    abstract void switchOn();

    
    void switchOff() {
        System.out.println("Device is switched OFF.");
    }
}


class Light extends Device {

    Light(String id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Light is glowing.");
    }
}

class Fan extends Device {

    Fan(String id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Fan starts rotating.");
    }
}


class AirConditioner extends Device {

    AirConditioner(String id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner starts cooling.");
    }
}


public class Abstract7 {

    public static void main(String[] args) {

        Device d1 = new Light("L101");
        Device d2 = new Fan("F102");
        Device d3 = new AirConditioner("AC103");

        System.out.println("----- LIGHT -----");
        Device.identifyDevice(d1.deviceId);
        d1.switchOn();
        d1.switchOff();

        System.out.println("\n----- FAN -----");
        Device.identifyDevice(d2.deviceId);
        d2.switchOn();
        d2.switchOff();

        System.out.println("\n----- AIR CONDITIONER -----");
        Device.identifyDevice(d3.deviceId);
        d3.switchOn();
        d3.switchOff();
    }
}