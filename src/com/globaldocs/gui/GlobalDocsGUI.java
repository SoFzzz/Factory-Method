package com.globaldocs.gui;

import com.globaldocs.batch.BatchProcessor;
import com.globaldocs.models.Country;
import com.globaldocs.models.Document;
import com.globaldocs.models.DocumentType;

import javax.swing.*;
import java.awt.*;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GlobalDocsGUI extends JFrame {

    private JComboBox<Country> countryCombo;
    private JComboBox<DocumentType> typeCombo;
    private JComboBox<String> formatCombo;
    private JTextArea consoleArea;
    private DefaultListModel<Document> batchListModel;

    private final List<Document> currentBatch;

    public GlobalDocsGUI() {
        super("Global Docs Solutions - Document Processing");
        currentBatch = new ArrayList<>();

        initUI();
        redirectSystemOut();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Top Panel: Control Form
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        topPanel.setBorder(BorderFactory.createTitledBorder("add document to batch"));

        topPanel.add(new JLabel("Country:"));
        countryCombo = new JComboBox<>(Country.values());
        topPanel.add(countryCombo);

        topPanel.add(new JLabel("Type:"));
        typeCombo = new JComboBox<>(DocumentType.values());
        topPanel.add(typeCombo);

        topPanel.add(new JLabel("Format:"));
        formatCombo = new JComboBox<>(new String[] { ".pdf", ".docx", ".xml", ".csv", ".txt", ".xlsx" });
        topPanel.add(formatCombo);

        JButton btnAdd = new JButton("Add Documents");
        btnAdd.addActionListener(e -> addDocument());
        topPanel.add(btnAdd);

        add(topPanel, BorderLayout.NORTH);

        // Center Panel: Batch List
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createTitledBorder("Current Document Batch"));

        batchListModel = new DefaultListModel<>();
        JList<Document> batchList = new JList<>(batchListModel);
        centerPanel.add(new JScrollPane(batchList), BorderLayout.CENTER);

        centerPanel.add(createCenterBottomPanel(), BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom Panel: Console Log
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Processing Console"));
        bottomPanel.setPreferredSize(new Dimension(800, 250));

        consoleArea = new JTextArea();
        consoleArea.setEditable(false);
        consoleArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        consoleArea.setBackground(new Color(30, 30, 30));
        consoleArea.setForeground(new Color(200, 200, 200));

        bottomPanel.add(new JScrollPane(consoleArea), BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createCenterBottomPanel() {
        JPanel centerBottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnProcess = new JButton("Process Batch");
        btnProcess.setBackground(new Color(60, 179, 113));
        btnProcess.setForeground(Color.WHITE);
        btnProcess.setFocusPainted(false);
        btnProcess.setFont(new Font("Arial", Font.BOLD, 14));
        btnProcess.addActionListener(e -> processBatch());
        centerBottomPanel.add(btnProcess);

        JButton btnClear = new JButton("Clear Batch");
        btnClear.setBackground(new Color(220, 53, 69)); // Red danger color
        btnClear.setForeground(Color.WHITE);
        btnClear.setFocusPainted(false);
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        btnClear.addActionListener(e -> {
            batchListModel.clear();
            currentBatch.clear();
        });
        centerBottomPanel.add(btnClear);
        return centerBottomPanel;
    }

    private void addDocument() {
        Country country = (Country) countryCombo.getSelectedItem();
        DocumentType type = (DocumentType) typeCombo.getSelectedItem();
        String format = (String) formatCombo.getSelectedItem();

        String id = "DOC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Document doc = new Document(id, type, format, country, "Simulated content");
        currentBatch.add(doc);
        batchListModel.addElement(doc);
    }

    private void processBatch() {
        if (currentBatch.isEmpty()) {
            JOptionPane.showMessageDialog(this, "The batch is empty. Add documents first.", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        consoleArea.setText(""); // clear console
        BatchProcessor processor = new BatchProcessor(this::logToConsole);

        // Execute in background thread to avoid freezing GUI
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                processor.processLote(new ArrayList<>(currentBatch));
                return null;
            }

            @Override
            protected void done() {
                batchListModel.clear();
                currentBatch.clear();
                logToConsole("--- Batch processed and cleared. Ready for the next one. ---");
            }
        }.execute();
    }

    private void logToConsole(String message) {
        SwingUtilities.invokeLater(() -> {
            consoleArea.append(message + "\n");
            consoleArea.setCaretPosition(consoleArea.getDocument().getLength());
        });
    }

    // Capture standard System.out to show it on our console text area
    private void redirectSystemOut() {
        PrintStream printStream = new PrintStream(System.out) {
            @Override
            public void println(String x) {
                logToConsole(x);
            }

            @Override
            public void print(String x) {
                logToConsole(x);
            }
        };
        System.setOut(printStream);
        System.setErr(printStream);
    }
}
