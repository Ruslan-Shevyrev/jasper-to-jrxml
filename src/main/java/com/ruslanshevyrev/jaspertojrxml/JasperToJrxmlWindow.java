package com.ruslanshevyrev.jaspertojrxml;

import java.awt.GridLayout;
import java.io.File;
import java.util.concurrent.ExecutionException;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.filechooser.FileNameExtensionFilter;

public class JasperToJrxmlWindow extends JFrame {
    private final JLabel sourceLabel = new JLabel("No report selected");
    private final JLabel directoryLabel = new JLabel("No output folder selected");
    private final JButton sourceButton = new JButton("Choose JASPER file");
    private final JButton directoryButton = new JButton("Choose output folder");
    private final JButton convertButton = new JButton("Convert JASPER to JRXML");
    private File source;
    private File directory;

    public JasperToJrxmlWindow() {
        super("Jasper to JRXML");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 180);
        setLocationRelativeTo(null);

        sourceButton.addActionListener(event -> chooseSource());
        directoryButton.addActionListener(event -> chooseDirectory());
        convertButton.setEnabled(false);
        convertButton.addActionListener(event -> convertReport());

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.add(sourceButton);
        panel.add(sourceLabel);
        panel.add(directoryButton);
        panel.add(directoryLabel);
        panel.add(convertButton);
        setContentPane(panel);
    }

    private void chooseSource() {
        JFileChooser chooser = new JFileChooser();
        chooser.setAcceptAllFileFilterUsed(false);
        chooser.setFileFilter(new FileNameExtensionFilter("Jasper reports (*.jasper)", "jasper"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            source = chooser.getSelectedFile();
            sourceLabel.setText(source.getName());
            sourceLabel.setToolTipText(source.getAbsolutePath());
            convertButton.setEnabled(directory != null);
        }
    }

    private void chooseDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            directory = chooser.getSelectedFile();
            directoryLabel.setText(directory.getAbsolutePath());
            directoryLabel.setToolTipText(directory.getAbsolutePath());
            convertButton.setEnabled(source != null);
        }
    }

    private void convertReport() {
        File selectedSource = source;
        if (!selectedSource.isFile() || !directory.isDirectory()) {
            showError("Select an existing JASPER file and output folder.");
            return;
        }

        String name = selectedSource.getName();
        int extension = name.lastIndexOf('.');
        String baseName = extension > 0 ? name.substring(0, extension) : name;
        File destination = new File(directory, baseName + ".jrxml");
        if (destination.exists() && JOptionPane.showConfirmDialog(this,
                "Replace existing file?\n" + destination.getAbsolutePath(),
                "Confirm replacement", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }

        sourceButton.setEnabled(false);
        directoryButton.setEnabled(false);
        convertButton.setEnabled(false);
        convertButton.setText("Converting...");
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                new JasperToJrxmlConverter().convert(selectedSource, destination);
                return null;
            }

            @Override
            protected void done() {
                try {
                    get();
                    JOptionPane.showMessageDialog(JasperToJrxmlWindow.this, "Saved to " + destination.getAbsolutePath());
                } catch (ExecutionException exception) {
                    showError(exception.getCause().toString());
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    showError("Conversion was interrupted.");
                } finally {
                    sourceButton.setEnabled(true);
                    directoryButton.setEnabled(true);
                    convertButton.setText("Convert JASPER to JRXML");
                    convertButton.setEnabled(true);
                }
            }
        }.execute();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Conversion failed", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JasperToJrxmlWindow().setVisible(true));
    }
}
