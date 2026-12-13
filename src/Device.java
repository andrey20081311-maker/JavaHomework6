public abstract class Device {

    private static int nextId = 1000;
    private int id;
    private String name;
    private boolean poweredOn = false;

    public Device(String name) {
        this.id = nextId;
        this.name = name;
        nextId++;
    }

    public int getId()
    {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public final boolean isPoweredOn() {
        return this.poweredOn;
    }

    public final void turnOn() {
        this.poweredOn = true;
    }

    public final void turnOff() {
        this.poweredOn = false;
    }

    public boolean getPoweredOn() {
        return this.poweredOn;
    }

    public String toString() {
        return "Device{" +
                "id=" + id +
                ", name='" + name +
                ", poweredOn=" + poweredOn +
                '}' + "\n";
    }

    public abstract void operate();
}
