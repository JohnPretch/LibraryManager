
package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.Year;

public class MainFrame extends JFrame {

    private Library library;
    private DefaultTableModel tableModel;
    private JTable bookTable;
    private JTextField searchField;

    public MainFrame() {
        library = new Library();

        setTitle("Personal Library Manager");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Personal Library Manager");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);

        String[] columns = {
                "ID", "Title", "Author", "Year", "Genre", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(bookTable);

        searchField = new JTextField(15);

        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear Search");
        JButton addButton = new JButton("Add Book");
        JButton editButton = new JButton("Edit Book");
        JButton deleteButton = new JButton("Delete Item");
        JButton borrowButton = new JButton("Borrow / Return");

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        topPanel.add(searchPanel, BorderLayout.SOUTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(borrowButton);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addBook());
        editButton.addActionListener(e -> editBook());
        deleteButton.addActionListener(e -> deleteBook());
        borrowButton.addActionListener(e -> borrowOrReturnBook());
        searchButton.addActionListener(e -> searchBook());

        clearButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
        });

        bookTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showItemDetails();
                }
            }
        });

        refreshTable();
    }

    private void addBook() {
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField yearField = new JTextField();

        String[] genres = {
                "Fiction", "Fantasy", "Mystery",
                "Romance", "Science", "History",
                "Horror", "Other"
        };

        JComboBox<String> genreBox = new JComboBox<>(genres);

        JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8));

        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Author:"));
        panel.add(authorField);
        panel.add(new JLabel("Year:"));
        panel.add(yearField);
        panel.add(new JLabel("Genre:"));
        panel.add(genreBox);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Add Book",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String yearText = yearField.getText().trim();
        String genre = (String) genreBox.getSelectedItem();

        if (title.isEmpty() || author.isEmpty() || yearText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        int year;

        try {
            year = Integer.parseInt(yearText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.");
            return;
        }

        if (year < 1450 || year > Year.now().getValue()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid year.");
            return;
        }

        Book book = new Book(getNextId(), title, year, author, genre);
        library.addItem(book);

        refreshTable();
        JOptionPane.showMessageDialog(this, "Book added successfully!");
    }

    private void editBook() {
        int selectedRow = bookTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to edit.");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        LibraryItem item = library.findItem(id);

        if (!(item instanceof Book)) {
            JOptionPane.showMessageDialog(this, "Only books can be edited here.");
            return;
        }

        Book book = (Book) item;

        JTextField titleField = new JTextField(book.getTitle());
        JTextField authorField = new JTextField(book.getAuthor());
        JTextField yearField = new JTextField(String.valueOf(book.getYear()));

        String[] genres = {
                "Fiction", "Fantasy", "Mystery",
                "Romance", "Science", "History",
                "Horror", "Other"
        };

        JComboBox<String> genreBox = new JComboBox<>(genres);
        genreBox.setSelectedItem(book.getGenre());

        JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8));

        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Author:"));
        panel.add(authorField);
        panel.add(new JLabel("Year:"));
        panel.add(yearField);
        panel.add(new JLabel("Genre:"));
        panel.add(genreBox);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Edit Book",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String yearText = yearField.getText().trim();
        String genre = (String) genreBox.getSelectedItem();

        if (title.isEmpty() || author.isEmpty() || yearText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        int year;

        try {
            year = Integer.parseInt(yearText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.");
            return;
        }

        if (year < 1450 || year > Year.now().getValue()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid year.");
            return;
        }

        book.setTitle(title);
        book.setAuthor(author);
        book.setYear(year);
        book.setGenre(genre);

        refreshTable();
        JOptionPane.showMessageDialog(this, "Book updated successfully!");
    }

    private void deleteBook() {
        int selectedRow = bookTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an item to delete.");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        String title = (String) tableModel.getValueAt(selectedRow, 1);

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete \"" + title + "\"?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmation == JOptionPane.YES_OPTION) {
            library.removeItem(id);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Item deleted successfully!");
        }
    }

    private void borrowOrReturnBook() {
        int selectedRow = bookTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book first.");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        LibraryItem item = library.findItem(id);

        if (!(item instanceof Book)) {
            JOptionPane.showMessageDialog(this, "Only books can be borrowed.");
            return;
        }

        Book book = (Book) item;

        if (!book.isBorrowed()) {
            String borrowerName = JOptionPane.showInputDialog(
                    this, "Enter the borrower's name:"
            );

            if (borrowerName == null) {
                return;
            }

            if (borrowerName.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Borrower's name cannot be empty.");
                return;
            }

            book.borrow(borrowerName.trim());

            JOptionPane.showMessageDialog(this, "Book borrowed successfully!");

        } else {
            int confirmation = JOptionPane.showConfirmDialog(
                    this,
                    "Return \"" + book.getTitle() + "\"?",
                    "Confirm Return",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmation == JOptionPane.YES_OPTION) {
                book.returnItem();
                JOptionPane.showMessageDialog(this, "Book returned successfully!");
            }
        }

        refreshTable();
    }

    private void searchBook() {
        String keyword = searchField.getText().trim();

        tableModel.setRowCount(0);

        for (LibraryItem item : library.searchItems(keyword)) {
            addItemToTable(item);
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);

        for (LibraryItem item : library.getAllItems()) {
            addItemToTable(item);
        }
    }

    private void addItemToTable(LibraryItem item) {
        if (item instanceof Book) {
            Book book = (Book) item;

            String status = book.isBorrowed() ? "Borrowed" : "Available";

            Object[] row = {
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getYear(),
                    book.getGenre(),
                    status
            };

            tableModel.addRow(row);

        } else if (item instanceof Magazine) {
            Magazine magazine = (Magazine) item;

            Object[] row = {
                    magazine.getId(),
                    magazine.getTitle(),
                    "N/A",
                    magazine.getYear(),
                    "Magazine",
                    "N/A"
            };

            tableModel.addRow(row);
        }
    }

    private void showItemDetails() {
        int selectedRow = bookTable.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        LibraryItem item = library.findItem(id);

        if (item != null) {
            JOptionPane.showMessageDialog(
                    this,
                    item.getDetails(),
                    "Item Details",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private int getNextId() {
        int highestId = 0;

        for (LibraryItem item : library.getAllItems()) {
            if (item.getId() > highestId) {
                highestId = item.getId();
            }
        }

        return highestId + 1;
    }
}
