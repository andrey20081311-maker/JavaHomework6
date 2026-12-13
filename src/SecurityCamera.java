public class SecurityCamera extends Device {

    private boolean nightVision = false;

    public SecurityCamera(String name) {
        super(name);
    }

    public void setNightVision(boolean enabled) {
        this.nightVision = enabled;
    }

    @Override
    public void operate() {
        System.out.println(this.getName() + "\n" +
                            "The cameras recording. Night vision " + (nightVision ? "on" : "off") + "\n");
    }

    @Override
    public String toString() {
        return super.toString() + "\n" + "SecurityCamera{" +
                "nightVision=" + (nightVision ? "on" : "off") +
                '}' + "\n";
    }
}
