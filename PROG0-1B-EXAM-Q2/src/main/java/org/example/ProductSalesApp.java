package org.example;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ProductSalesApp extends JFrame {

    private JTextArea dataArea;
    private JLabel yearsProcessedLabel;

    private int[][] salesData = {
            {300, 150, 700}, // Year 1
            {250, 200, 600}  // Year 2
    };

    private final int salesLimit = 500;

    private ProductSales productSales = new ProductSales(salesData, salesLimit);

    public ProductSalesApp() {
        setLayout(new BorderLayout());

        buildMenu();

        JPanel buttonPanel = new JPanel();
        JButton loadButton = new JButton("Load Product Data");
        JButton saveButton = new JButton("Save Product Data");
        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);
        add(buttonPanel, BorderLayout.NORTH);

        dataArea = new JTextArea(5, 20);
        dataArea.setEditable(false);
        add(new JScrollPane(dataArea), BorderLayout.CENTER);

        yearsProcessedLabel = new JLabel("Years Processed: " + productSales.GetProductsProcessed());
        add(yearsProcessedLabel, BorderLayout.SOUTH);

        loadButton.addActionListener(e -> loadProductData());
        saveButton.addActionListener(e -> saveProductData());

        loadProductData();

        setSize(350, 260);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void buildMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem loadItem = new JMenuItem("Load Product Data");
        JMenuItem saveItem = new JMenuItem("Save Product Data");
        JMenuItem clearItem = new JMenuItem("Clear");

        loadItem.addActionListener(e -> loadProductData());
        saveItem.addActionListener(e -> saveProductData());
        clearItem.addActionListener(e -> {
            dataArea.setText("");
            yearsProcessedLabel.setText("Years Processed: ");
        });

        toolsMenu.add(loadItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);

        setJMenuBar(menuBar);
    }

    private void loadProductData() {
        dataArea.setText(
                "Total Sales: " + productSales.GetTotalSales() + "\n" +
                        "Average Sales: " + productSales.GetAverageSales() + "\n" +
                        "Sales over limit: " + productSales.GetSalesOverLimit() + "\n" +
                        "Sales under limit: " + productSales.GetSalesUnderLimit()
        );

        yearsProcessedLabel.setText("Years Processed: " + productSales.GetProductsProcessed());
    }

    private void saveProductData() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(dataArea.getText());
                JOptionPane.showMessageDialog(this, "Data saved to " + file.getAbsolutePath());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new ProductSalesApp();
    }
}