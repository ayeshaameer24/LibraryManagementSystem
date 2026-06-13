package ui;

import model.Book;
import service.LibraryService;
import exception.BookNotFoundException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LibraryGUI extends JFrame {

    private JTextField idField;
    private JTextField titleField;
    private JTextField authorField;

    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel statusLabel;

    private LibraryService service;

    public LibraryGUI() {

        service = new LibraryService();

        setTitle("Library Management System");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("Library Management System", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));

        add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Book Information"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        Dimension fieldSize = new Dimension(250, 30);

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Book ID:"), gbc);

        gbc.gridx = 1;
        idField = new JTextField();
        idField.setPreferredSize(fieldSize);
        formPanel.add(idField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Title:"), gbc);

        gbc.gridx = 1;
        titleField = new JTextField();
        titleField.setPreferredSize(fieldSize);
        formPanel.add(titleField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Author:"), gbc);

        gbc.gridx = 1;
        authorField = new JTextField();
        authorField.setPreferredSize(fieldSize);
        formPanel.add(authorField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addBtn = new JButton("Add Book");
        JButton viewBtn = new JButton("View Books");
        JButton searchBtn = new JButton("Search Book");
        JButton deleteBtn = new JButton("Delete Book");
        JButton issueBtn = new JButton("Issue Book");
        JButton returnBtn = new JButton("Return Book");
        JButton clearBtn = new JButton("Clear Fields");

        Dimension btnSize = new Dimension(130, 30);

        JButton[] buttons = {addBtn, viewBtn, searchBtn, deleteBtn, issueBtn, returnBtn, clearBtn};
        for (JButton b : buttons) {
            b.setPreferredSize(btnSize);
            buttonPanel.add(b);
        }

        String[] cols = {"ID", "Title", "Author", "Status"};
        tableModel = new DefaultTableModel(cols, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Books Record"));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        JPanel centerTop = new JPanel();
        centerTop.setLayout(new BoxLayout(centerTop, BoxLayout.Y_AXIS));
        centerTop.add(formPanel);
        centerTop.add(buttonPanel);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(centerTop, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        statusLabel = new JLabel("Ready");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(statusLabel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String title = titleField.getText();
                String author = authorField.getText();

                if (title.isEmpty() || author.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields required");
                    return;
                }

                service.addBook(new Book(id, title, author));
                statusLabel.setText("Book Added");
                JOptionPane.showMessageDialog(this, "Book Added");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input");
            }
        });

        viewBtn.addActionListener(e -> refreshTable());

        searchBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                Book b = service.searchBook(id);

                titleField.setText(b.getTitle());
                authorField.setText(b.getAuthor());

                statusLabel.setText("Book Found");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        deleteBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                service.deleteBook(id);

                refreshTable();
                clearFields();

                statusLabel.setText("Book Deleted");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        issueBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                service.issueBook(id);

                refreshTable();
                statusLabel.setText("Book Issued");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        returnBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                service.returnBook(id);

                refreshTable();
                statusLabel.setText("Book Returned");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        clearBtn.addActionListener(e -> clearFields());

        setVisible(true);
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Book b : service.getBooks()) {
            tableModel.addRow(new Object[]{
                    b.getId(),
                    b.getTitle(),
                    b.getAuthor(),
                    b.isIssued() ? "Issued" : "Available"
            });
        }
    }

    private void clearFields() {
        idField.setText("");
        titleField.setText("");
        authorField.setText("");
    }
}