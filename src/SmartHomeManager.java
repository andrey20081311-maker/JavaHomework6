public class SmartHomeManager {

    private Device[] generateDevices() {
        Device[] homeDevices = new Device[10];

        SmartLight light1 = new SmartLight("Living Room Light");
        light1.setBrightness(80);
        light1.setTemperature(4000);
        homeDevices[0] = light1;

        SmartLight light2 = new SmartLight("Kitchen Light");
        light2.setBrightness(60);
        light2.setTemperature(5000);
        homeDevices[1] = light2;

        RGBLight rgbLight1 = new RGBLight("Gaming Room Light");
        rgbLight1.setBrightness(90);
        rgbLight1.setTemperature(3500);
        rgbLight1.setColor("Blue");
        homeDevices[2] = rgbLight1;

        RGBLight rgbLight2 = new RGBLight("Bedroom Light");
        rgbLight2.setBrightness(30);
        rgbLight2.setTemperature(2700);
        rgbLight2.setColor("Purple");
        homeDevices[3] = rgbLight2;

        Thermostat temperature1 = new Thermostat("Living Room AC");
        temperature1.setTargetTemperature(24);
        homeDevices[4] = temperature1;

        Thermostat temperature2 = new Thermostat("Bedroom AC");
        temperature2.setTargetTemperature(20);
        homeDevices[5] = temperature2;

        SecurityCamera securityCam1 = new SecurityCamera("Entrance Camera");
        securityCam1.setNightVision(true);
        homeDevices[6] = securityCam1;

        SecurityCamera securityCam2 = new SecurityCamera("Garden Camera");
        securityCam2.setNightVision(false);
        homeDevices[7] = securityCam2;

        SmartLock lock1 = new SmartLock("Front Door");
        lock1.lock();
        homeDevices[8] = lock1;

        SmartLock lock2 = new SmartLock("Back Door");
        lock2.unlock();
        homeDevices[9] = lock2;

        return homeDevices;
    }

    public void printDevices(Device[] devices) {
        for (int i = 0; i < devices.length; i++) {
            System.out.println(devices[i] + "\n");
        }
    }

    public void operateActiveDevices(Device[] devices) {
        for (int i = 0; i < devices.length; i++) {
            if (devices[i].isPoweredOn()) {
                devices[i].operate();
            }
        }
    }

    public int countActiveDevices(Device[] devices) {
        int count = 0;
        for (int i = 0; i < devices.length; i++) {
            if (devices[i].isPoweredOn()) {
                count++;
            }
        }
        return count;
    }

    public void turnOffAllDevices(Device[] devices) {
        for (int i = 0; i < devices.length; i++) {
            devices[i].turnOff();
        }
    }

    public void start() {
        Device[] homeDevices = generateDevices();

        printDevices(homeDevices);

        homeDevices[0].turnOn();
        homeDevices[2].turnOn();
        homeDevices[4].turnOn();
        homeDevices[6].turnOn();
        homeDevices[9].turnOn();

        System.out.println(countActiveDevices(homeDevices));

        operateActiveDevices(homeDevices);

        homeDevices[2].turnOff();
        System.out.println(countActiveDevices(homeDevices));

        homeDevices[0].turnOff();
        homeDevices[4].turnOff();
        homeDevices[6].turnOff();
        homeDevices[9].turnOff();
        System.out.println(countActiveDevices(homeDevices));

        printDevices(homeDevices);
    }
}
