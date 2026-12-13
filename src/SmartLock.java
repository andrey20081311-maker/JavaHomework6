final public class SmartLock extends Device {

    private boolean locked = true;

    public SmartLock(String name) {
        super(name);
    }

    public void lock() {
        locked = true;
    }

    public void unlock() {
        locked = false;
    }

    @Override
    public void operate() {
        System.out.println(this.getName() + "\n" +
                            "The lock is " + (locked ? "locked" : "unlocked") + "\n");
    }

    @Override
    public String toString() {
        return super.toString() + "\n" + "SmartLock{" +
                "locked=" + (locked ? "locked" : "unlocked") +
                '}' + "\n";
    }
}
