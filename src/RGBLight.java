public class RGBLight extends SmartLight {

    private String color = "White";

    public RGBLight(String name) {
        super(name);
    }

    public RGBLight setColor(String color) {
        this.color = color;
        return this;
    }

    @Override
    public void operate() {
        super.operate();
        System.out.println("Color: " + this.color + "\n");
    }

    @Override
    public String toString() {
        return super.toString() + "\n" + "RGBLight{" +
                "color='" + color + '\'' +
                '}' + "\n";
    }
}
