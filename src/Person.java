public class Person implements Comparable<Person> {

    private String namn;
    private int fodelsear;

    // Konstruktor
    public Person(String namn, int fodelsear) {
        this.namn = namn;
        this.fodelsear = fodelsear;
    }

    // Getters
    public String getNamn() {
        return namn;
    }

    public int getFodelsear() {
        return fodelsear;
    }

    // toString
    @Override
    public String toString() {
        return namn + " (" + fodelsear + ")";
    }

    // Sortering (valfritt - sortera på namn)
    @Override
    public int compareTo(Person other) {
        return this.namn.compareToIgnoreCase(other.namn);
    }
}
