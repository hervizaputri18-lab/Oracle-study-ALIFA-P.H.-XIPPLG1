public class Instrument {
    protected String name;

    public Instrument(String name) {
        this.name = name;
    }

    public void play() {
        System.out.println(name + " sedang dimainkan.");
    }
}