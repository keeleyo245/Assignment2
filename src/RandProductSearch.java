import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandProductSearch extends JFrame {

    JTextField txtSearch = new JTextField(20);
    JTextArea results = new JTextArea(10, 40);
    JButton btnSearch = new JButton("Search");
    JButton btnQuit = new JButton("Quit");

    public RandProductSearch() {

        results.setEditable(false);

        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Partial Product Name:"));
        top.add(txtSearch);
        top.add(btnSearch);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(results), BorderLayout.CENTER);
        add(btnQuit, BorderLayout.SOUTH);

        btnSearch.addActionListener(e -> searchProducts());
        btnQuit.addActionListener(e -> System.exit(0));

        setTitle("Random Product Search");
        setSize(600, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void searchProducts() {
        results.setText("");

        try (RandomAccessFile raf = new RandomAccessFile("products.dat", "r")) {

            int total = (int)(raf.length() / Product.RECORD_SIZE);
            String target = txtSearch.getText().toLowerCase();

            for (int i = 0; i < total; i++) {
                raf.seek(i * Product.RECORD_SIZE);
                Product p = Product.readFromRAF(raf);

                if (p.getName().toLowerCase().contains(target)) {
                    results.append(p.toString() + "\n");
                }
            }

        } catch (IOException e) {
            results.setText("Error reading file.");
        }
    }

    public static void main(String[] args) {
        new RandProductSearch();
    }
}