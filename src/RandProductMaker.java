import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandProductMaker extends JFrame {

    JTextField txtID = new JTextField(10);
    JTextField txtName = new JTextField(30);
    JTextField txtDesc = new JTextField(50);
    JTextField txtCost = new JTextField(10);
    JTextField txtCount = new JTextField(5);

    JButton btnAdd = new JButton("Add");
    JButton btnQuit = new JButton("Quit");

    RandomAccessFile raf;
    int recordCount;

    public RandProductMaker() throws IOException {

        raf = new RandomAccessFile("products.dat", "rw");
        recordCount = (int)(raf.length() / Product.RECORD_SIZE);

        txtCount.setText(String.valueOf(recordCount));
        txtCount.setEditable(false);

        setLayout(new GridLayout(6, 2));

        add(new JLabel("Product ID:")); add(txtID);
        add(new JLabel("Name:")); add(txtName);
        add(new JLabel("Description:")); add(txtDesc);
        add(new JLabel("Cost:")); add(txtCost);
        add(new JLabel("Record Count:")); add(txtCount);
        add(btnAdd); add(btnQuit);

        btnAdd.addActionListener(e -> addRecord());
        btnQuit.addActionListener(e -> System.exit(0));

        setTitle("Random Product Maker");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void addRecord() {
        try {
            String id = txtID.getText().trim();
            String name = txtName.getText().trim();
            String desc = txtDesc.getText().trim();
            double cost = Double.parseDouble(txtCost.getText().trim());

            if (id.isEmpty() || name.isEmpty() || desc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            Product p = new Product(id, name, desc, cost);

            raf.seek(raf.length());
            p.writeToRAF(raf);

            recordCount++;
            txtCount.setText(String.valueOf(recordCount));

            txtID.setText("");
            txtName.setText("");
            txtDesc.setText("");
            txtCost.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    public static void main(String[] args) throws IOException {
        new RandProductMaker();
    }
}