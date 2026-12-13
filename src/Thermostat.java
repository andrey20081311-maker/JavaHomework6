public class Thermostat extends Device {

    private int targetTemperature = 22;

    public Thermostat(String name)
    {
        super(name);
    }

    public void setTargetTemperature(int value) {
        if (value >= 16 && value <= 30) {
            this.targetTemperature = value;
        }
    }

    @Override
    public void operate() {
        System.out.println(this.getName() + "\n" +
                            "Adjusting temperature to: " + this.targetTemperature + "\n");
    }

    @Override
    public String toString() {
        return super.toString() + "\n" + "Thermostat{" +
                "targetTemperature=" + targetTemperature +
                '}' + "\n";
    }
}
