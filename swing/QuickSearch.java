package com.student.swing;

import com.student.dao.StudentDAO;
import com.student.model.Student;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Font;

public class QuickSearch extends JFrame {

    private final StudentDAO studentDAO;

    public QuickSearch() {
        // Initialize the DAO
        studentDAO = new StudentDAO();

        // --- Setup the JFrame ---
        setTitle("Quick Student Search");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setLayout(new BorderLayout(10, 10));

        // --- Top Panel (Input) ---
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Enter Student ID:"));
        JTextField idField = new JTextField(10);
        topPanel.add(idField);
        JButton searchButton = new JButton("Search");
        topPanel.add(searchButton);

        // --- Center Panel (Results) ---
        JTextArea resultsArea = new JTextArea();
        resultsArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultsArea.setEditable(false);
        resultsArea.setMargin(new java.awt.Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(resultsArea);

        // --- Button Action ---
        searchButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                Student student = studentDAO.getStudentById(id);

                if (student != null) {
                    // Format and display the student data
                    String data = "Student Found:\n\n" +
                                  "ID:     " + student.getId() + "\n" +
                                  "Name:   " + student.getName() + "\n" +
                                  "Email:  " + student.getEmail() + "\n" +
                                  "Phone:  " + student.getPhone() + "\n" +
                                  "Course: " + student.getCourse() + "\n" +
                                  "DOB:    " + student.getDob() + "\n" +
                                  "Address:" + student.getAddress();
                    resultsArea.setText(data);
                } else {
                    resultsArea.setText("No student found with ID: " + id);
                }
            } catch (NumberFormatException ex) {
                resultsArea.setText("Error: Please enter a valid number.");
            }
        });

        // Add panels to frame
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        // Run the Swing application
        SwingUtilities.invokeLater(() -> {
            new QuickSearch().setVisible(true);
        });
    }
}