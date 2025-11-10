import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Window {
    private  JFrame frame;
    private JButton button;
    private JButton button2;
    private JPanel panel;
    private JLabel label;
    private JTextField field;
    private JTextField field2;
    private JTextArea area;
    private JMenuBar menuBar;
    private JMenu fileMenu;
    private JMenu toolsMenu;
    private JMenuItem exitItem;
    private JMenuItem loadItem;
    private JMenuItem saveItem;
    private JMenuItem clearItem;
    private String fileName= "data.txt";
ProductSales sales = new ProductSales();

    public Window(){
        frame = new JFrame();
        frame.setSize(450,600);
        frame.setLayout(new GridLayout(0,1) );
        frame.setTitle("Eternal Pain");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(new FlowLayout());

        menuBar = new JMenuBar();

        fileMenu = new JMenu("File");
        exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        toolsMenu = new JMenu("Tools");
        loadItem = new JMenuItem("Load product data");
        loadItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))){
                    String fileLine;
                    while ((fileLine = reader.readLine()) != null ){
                        System.out.println(fileLine);
                    }
                } catch (IOException ex) {
                    System.out.println("error reading file:" +ex.getMessage());
                }

                    int totalSales = sales.GetTotalSales();
                    int overSales = sales.GetOverSalesLimit();
                    int underSales = sales.GetUnderSalesLimit();
                    int averageSales = sales.GetAverageSales();
                    int yearsProcessed = sales.GetProductsProcessed();

                    String report = "Total Sales: " + totalSales + "\n" +
                            "Average Sales: " + averageSales + "\n" +
                            "Sales Over Limit: " + overSales + "\n" +
                            "Sales Under Limit: " + underSales + "\n" +
                            "Years Processed: " + yearsProcessed;
                    area.setText(report);
                    label.setText("Years Processed: "+yearsProcessed);

                } catch (NumberFormatException exception){

                    area.setText("Invalid input! Please enter numeric values for tickets and price.");
                }



            }
        });
        toolsMenu.add(loadItem);

        saveItem = new JMenuItem("Save product Data");
        saveItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try (FileWriter writer = new FileWriter(fileName)){
                    writer.write(area.getText());
                } catch (IOException ex) {
                    System.out.println("error reading file:" +ex.getMessage());
                }

            }
        });
        toolsMenu.add(saveItem);

        clearItem = new JMenuItem("Clear");
        clearItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                area.setText(" ");
                label.setText(" ");
            }
        });
        toolsMenu.add(clearItem);
        menuBar.add(toolsMenu);

        label = new JLabel("Years Processed: ");


        area = new JTextArea(5, 20);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);


        button = new JButton("Load product data");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))){
                        String fileLine;
                        while ((fileLine = reader.readLine()) != null ){
                            System.out.println(fileLine);
                        }
                    } catch (IOException ex) {
                        System.out.println("error reading file:" +ex.getMessage());
                    }

                    int totalSales = sales.GetTotalSales();
                    int overSales = sales.GetOverSalesLimit();
                    int underSales = sales.GetUnderSalesLimit();
                    int averageSales = sales.GetAverageSales();
                    int yearsProcessed = sales.GetProductsProcessed();

                    String report = "Total Sales: " + totalSales + "\n" +
                            "Average Sales: " + averageSales + "\n" +
                            "Sales Over Limit: " + overSales + "\n" +
                            "Sales Under Limit: " + underSales + "\n" +
                            "Years Processed: " + yearsProcessed;
                    area.setText(report);
                    label.setText("Years Processed: "+yearsProcessed);

                } catch (NumberFormatException exception){

                    area.setText("Invalid input! Please enter numeric values for tickets and price.");
                }



            }
        });


        button2 = new JButton("Save Product data");
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try (FileWriter writer = new FileWriter(fileName)){
                    writer.write(area.getText());
                } catch (IOException ex) {
                    System.out.println("error reading file:" +ex.getMessage());
                }
            }
        });
        panel.add(button);
        panel.add(button2);
        panel.add(area);
        panel.add(label);

        frame.setJMenuBar(menuBar);
        frame.add(panel);
    }

    public void show(){
        frame.setVisible(true);
    }
}
