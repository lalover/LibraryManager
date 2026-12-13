package com.library.ui;

import com.library.model.*;
import com.library.service.Library;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame{
        private Library library;
        private ItemFormPanel IFP;
        private JTable table;
        private DefaultTableModel tableM;
        private JTextField seaarchF; //me mistake looks funny me keep
        private JButton addB;
        private JButton updateB;
        private JButton deleteB;
        private JButton borrowB;
        private JButton returnB;
        private JButton seaarchB;
        private JButton clearB;
        private int selectId = -1;

        public MainFrame(){
            library = new Library();
            setTitle("Personal Library Management app");
            setSize(1000, 670);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            //I was conflicted on how to arranged these guys
            initializeComponents();
            createLayout();
            registerEvents();
            refreshTable(library.getALL());
        }
        private void initializeComponents(){
            IFP = new ItemFormPanel();
            String[] columns = {"ID","Title","Author","Year","Genre / Issue","Status"};
            tableM = new DefaultTableModel(columns, 0){
                @Override
                public boolean isCellEditable(int row, int column){
                    return false;
                }
            };
            table = new JTable(tableM);
            table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            table.setRowHeight(30);
            seaarchF = new JTextField(20);

            addB = new JButton("ADD");
            updateB = new JButton("UPDATE");
            deleteB = new JButton("DELETE   ");
            borrowB = new JButton("BORROW");
            returnB = new JButton("RETURN");
            seaarchB = new JButton("SEARCH");//I was really thinking of making this SEAARCH too
            clearB = new JButton("CLEAR");
        }
        private void createLayout(){
            setLayout(new BorderLayout(10, 10));
            JPanel northP = new JPanel(new BorderLayout(5, 10));
            JPanel seaarchP = new JPanel(new FlowLayout(FlowLayout.CENTER));
            seaarchP.setBorder(BorderFactory.createTitledBorder("Search"));
            seaarchP.add(new JLabel("Title/Author:"));
            seaarchP.add(seaarchF);
            seaarchP.add(seaarchB);
            seaarchP.add(clearB);
            northP.add(IFP, BorderLayout.NORTH);
            northP.add(seaarchP, BorderLayout.SOUTH);
            JScrollPane scrollP = new JScrollPane(table);
            JPanel tableP = new JPanel(new BorderLayout());
            tableP.setBorder(BorderFactory.createTitledBorder("Library Collection"));
            tableP.add(scrollP, BorderLayout.CENTER);
            JPanel buttonP = new JPanel(new FlowLayout(FlowLayout.CENTER,110,10));
            buttonP.add(addB);
            buttonP.add(updateB);
            buttonP.add(deleteB);
            buttonP.add(borrowB);
            buttonP.add(returnB);
            add(northP,BorderLayout.NORTH);
            add(tableP,BorderLayout.CENTER);
            add(buttonP,BorderLayout.SOUTH);
        }
        private void registerEvents(){
            //same thing in MainFrame() all its workings are below while i call on top
            addB.addActionListener(e -> addI());
            updateB.addActionListener(e -> updateI());
            deleteB.addActionListener(e -> deleteI());
            seaarchB.addActionListener(e -> seaarchI());
            clearB.addActionListener(e -> {seaarchF.setText("");clearForm();refreshTable(library.getALL());});//>:D
            borrowB.addActionListener(e -> borrowI());
            returnB.addActionListener(e -> returnI());
            table.getSelectionModel().addListSelectionListener(e -> {
                if(!e.getValueIsAdjusting()){
                    loadSelectedItem();
                }
            });
            //interesting how this is how they make it so that 2 clicks or more if you want will give a different result
            table.addMouseListener(new java.awt.event.MouseAdapter(){
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e){
                    if(e.getClickCount() == 2){
                        LibraryItem item = getSelectedItem();
                        if(item != null){
                            JOptionPane.showMessageDialog(MainFrame.this,item.getDetails(),"Item Details",JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                }
            });
        }

    private void addI() {
        try {
            String title = IFP.getTitleF();
            String author = IFP.getAuthorF();
            int year = Integer.parseInt(IFP.getYearF());
            int id = library.newId();
            LibraryItem item;
            if (IFP.getItemType().equals("Book")) {
                item = new Book(id, title, author, year, IFP.getGenreF());
            } else {
                item = new Magazine(id, title, year, 1);
            }
            library.add(item);
            refreshTable(library.getALL());
            clearForm();
            JOptionPane.showMessageDialog(this, "Item successfully added");

        } catch (NumberFormatException ex) {
            showError("Year must be a year.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        } catch (Exception ex) {
            showError("Cant add item what are you writing?");
        }
    }
    private void updateI(){
            if(selectId == -1){
                showError("wat pick properly");
                return;
            }
            try{
                LibraryItem oldI = library.getUsingId(selectId);
                if(oldI == null){
                    showError("It doesnt exist wake up");
                    return;
                }
                String title = IFP.getTitleF();
                int year = Integer.parseInt(IFP.getYearF());
                LibraryItem updatedI;
                if(oldI instanceof Book){
                    Book oldB = (Book) oldI;
                    updatedI = new Book(selectId,title,IFP.getAuthorF(),year,IFP.getGenreF());
                    if(oldB.isBorrowed()){
                        ((Book) updatedI).borrow(oldB.getBorrower());
                    }
                }else {
                    Magazine oldM = (Magazine) oldI;
                    updatedI = new Magazine(selectId, title, year, oldM.getIssueNum());
                    if (oldM.isBorrowed()) {((Magazine) updatedI).borrow(oldM.getBorrower());}
                }
                library.update(selectId, updatedI);
                refreshTable(library.getALL());
                clearForm();
                JOptionPane.showMessageDialog(this, "Item successfully updated!");
            } catch (NumberFormatException ex) {
                showError("Year must be a valid whole number.");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                showError(ex.getMessage());
            } catch (Exception ex) {
                showError("Unable to update item.");
            }
    }
    private void deleteI() {
        if (selectId == -1) {
            showError("Please select an item to kill.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Are you ABSOLUTELY sure you want to delete T H I S item?", "Confirm Death", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            library.remove(selectId);
            refreshTable(library.getALL());
            clearForm();
            JOptionPane.showMessageDialog(this, "Item successfully KILLED!!! :D");
        }
    }
    private void seaarchI() {
        String keyword = seaarchF.getText().trim();
        List<LibraryItem> results = library.search(keyword);
        refreshTable(results);
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nothing Found my guy");
        }
    }
    private void borrowI() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            showError("P L E A S E select an item to borrow.:D");
            return;
        }
        if (!(item instanceof Borrowable)) {
            showError("This item can                not be borrowed.");
            return;
        }
        Borrowable borrowable = (Borrowable) item;
        if (borrowable.isBorrowed()) {
            showError("SOMEONE ELSE BORROWED IT SO GO TO A DIFFERENT LIBRARY BAKA!");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Enter the borrower's name(we wont judge):", "Borrow Item", JOptionPane.QUESTION_MESSAGE);
        if (name == null) {
            return;
        }
        try {
            borrowable.borrow(name);
            refreshTable(library.getALL());
            JOptionPane.showMessageDialog(this, "Item successfully borrowed by " + name.trim());
        } catch (IllegalArgumentException | IllegalStateException ex) {
            showError(ex.getMessage());
        }
    }
    private void returnI() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            showError("Please select an anything to return to me.");
            return;
        }
        if (!(item instanceof Borrowable)) {
            showError("I aint letting you give it BACK HAHAHA!!!");
            return;
        }
        Borrowable borrowable = (Borrowable) item;
        if (!borrowable.isBorrowed()) {
            showError("Availability is true");
            return;
        }
        borrowable.returnItem();
        refreshTable(library.getALL());
        JOptionPane.showMessageDialog(this, "Item successfully returned! :)");
    }
    private void loadSelectedItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            selectId = -1;
            return;
        }
        selectId = item.getId();
        IFP.setTitleF(item.getTitle());
        IFP.setYearF(item.getYear());
        if (item instanceof Book) {
            Book book = (Book) item;
            IFP.setItemType("Book");
            IFP.setAuthorF(book.getAuthor());
            IFP.setGenreF(book.getGenre());
        } else if (item instanceof Magazine) {
            IFP.setItemType("Magazine");
            IFP.setAuthorF("");
        }
    }
    private LibraryItem getSelectedItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return null;
        }
        int modelRow = table.convertRowIndexToModel(row);
        int id = (int) tableM.getValueAt(modelRow, 0);
        return library.getUsingId(id);
    }
    private void refreshTable(List<LibraryItem> items) {
        tableM.setRowCount(0);
        for (LibraryItem item : items) {
            String author = "";
            String genre = "";
            if (item instanceof Book) {
                Book book = (Book) item;
                author = book.getAuthor();
                genre = book.getGenre();
            } else if (item instanceof Magazine) {
                Magazine magazine = (Magazine) item;
                genre = "Issue " + magazine.getIssueNum();
            }
            String status = ((Borrowable) item).isBorrowed() ? "Borrowed" : "Available";
            tableM.addRow(new Object[]{item.getId(), item.getTitle(), author, item.getYear(), genre, status});
        }
    }
    private void clearForm() {
        IFP.clearForm();
        selectId = -1;
        table.clearSelection();
    }
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }
}