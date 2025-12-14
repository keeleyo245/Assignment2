import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.util.Objects;

public class Product implements Serializable {

    private String ID;
    private String name;
    private String description;
    private double cost;

    public static final int ID_LEN = 6;
    public static final int NAME_LEN = 35;
    public static final int DESC_LEN = 75;

    public static final int RECORD_SIZE =
            (ID_LEN + NAME_LEN + DESC_LEN) * 2 + 8;

    public Product(String ID, String name, String description, double cost) {
        this.ID = ID;
        this.name = name;
        this.description = description;
        if (cost < 0) {
            throw new IllegalArgumentException("Cost cannot be negative");
        }
        this.cost = cost;
    }

    public String getID() { return ID; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getCost() { return cost; }


    private String padString(String s, int length) {
        if (s.length() > length) {
            return s.substring(0, length);
        }
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < length) {
            sb.append(" ");
        }
        return sb.toString();
    }

    public void writeToRAF(RandomAccessFile raf) throws IOException {
        raf.writeChars(padString(ID, ID_LEN));
        raf.writeChars(padString(name, NAME_LEN));
        raf.writeChars(padString(description, DESC_LEN));
        raf.writeDouble(cost);
    }

    public static Product readFromRAF(RandomAccessFile raf) throws IOException {
        char[] idChars = new char[ID_LEN];
        char[] nameChars = new char[NAME_LEN];
        char[] descChars = new char[DESC_LEN];

        for (int i = 0; i < ID_LEN; i++) idChars[i] = raf.readChar();
        for (int i = 0; i < NAME_LEN; i++) nameChars[i] = raf.readChar();
        for (int i = 0; i < DESC_LEN; i++) descChars[i] = raf.readChar();

        double cost = raf.readDouble();

        return new Product(
                new String(idChars).trim(),
                new String(nameChars).trim(),
                new String(descChars).trim(),
                cost
        );
    }

    @Override
    public String toString() {
        return ID + "  " + name + "  " + description + "  $" + cost;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return Double.compare(product.cost, cost) == 0 &&
                Objects.equals(ID, product.ID) &&
                Objects.equals(name, product.name) &&
                Objects.equals(description, product.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ID, name, description, cost);
    }
}