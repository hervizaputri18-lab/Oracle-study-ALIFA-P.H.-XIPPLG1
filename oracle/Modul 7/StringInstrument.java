public class StringInstrument extends Instrument {
    protected int numberOfStrings;

    public StringInstrument(String name, int numberOfStrings) {
        super(name);
        this.numberOfStrings = numberOfStrings;
    }

    public void tune() {
        System.out.println(name + " memiliki " + numberOfStrings + " senar.");
    }
} {
    
}
