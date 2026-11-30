public class Guitar extends StringInstrument {

    public Guitar(String name, int numberOfStrings) {
        super(name, numberOfStrings);
    }

    @Override
    public void play() {
        System.out.println("Gitar dimainkan dengan dipetik.");
    }
}