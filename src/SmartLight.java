public class SmartLight extends Device {

    private int brightness = 50;
    private int temperature = 3000;

    public SmartLight(String name) {
        super(name);
    }

    public SmartLight setTemperature(int value)
    {
        if (value >= 2700 && value <= 6500) {
            this.temperature = value;
        }
        return this;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
    }

    @Override
    public void operate(){
        System.out.println(this.getName() + "\n" +
                            "Brightness: " + this.brightness + "\n" +
                            "Temperature: " + this.temperature + "\n");
    }

    @Override
    public String toString() {
        return super.toString() + "\n" + "SmartLight{" +
                "brightness=" + brightness +
                ", temperature=" + temperature +
                '}' + "\n";
    }
}
