package com.library.ui;

import javax.swing.*;
import java.awt.*;
public class ItemFormPanel extends JPanel{

    private JTextField titleF = new JTextField(15);
    private JTextField authorF = new JTextField(15);
    private JTextField yearF = new JTextField(15);
    private JComboBox<String> genreB;
    private JComboBox<String> typeB;

    public ItemFormPanel(){
        setLayout(new GridLayout(2,5,8,8));
        setBorder(BorderFactory.createTitledBorder("Library Information"));
        genreB = new JComboBox<>(new String[]{"Fiction", "Non-Fiction","Other"});
        typeB = new JComboBox<>(new String[]{"Book","Magazine"});
        add(new JLabel("Item Type:"));
        add(new JLabel("Title:"));
        add(new JLabel("Author:"));
        add(new JLabel("Year:"));
        add(new JLabel("Genre:"));
        add(typeB);
        add(titleF);
        add(authorF);
        add(yearF);
        add(genreB);
        typeB.addActionListener(e->{
            boolean isBook = typeB.getSelectedItem().equals("Book");
            authorF.setEnabled(isBook);
            genreB.setEnabled(isBook);
            if(!isBook){
                authorF.setText("");
            }
        });
    }

    public JComboBox<String> getTypeB() {
        return typeB;
    }
    public void setTypeB(JComboBox<String> typeB) {
        this.typeB = typeB;
    }

    public String getYearF() {
        return yearF.getText();
    }
    public void setYearF(int year) {
        yearF.setText(String.valueOf(year));
    }

    public String getAuthorF() {
        return authorF.getText();
    }
    public void setAuthorF(String author) {
        authorF.setText(author);
    }

    public String getTitleF() {
        return titleF.getText();
    }
    public void setTitleF(String title) {
        titleF.setText(title);
    }

    public String getGenreF() {
        return (String) genreB.getSelectedItem();
    }
    public void setGenreF(String genre) {
        genreB.setSelectedItem(genre);
    }

    public String getItemType() {
        return (String) typeB.getSelectedItem();
    }
    public void setItemType(String type) {
        typeB.setSelectedItem(type);
    }

    public void clearForm(){
        titleF.setText("");
        authorF.setText("");
        yearF.setText("");
        typeB.setSelectedIndex(0);
        genreB.setSelectedIndex(0);
        authorF.setEnabled(true);
        genreB.setEnabled(true);
    }
}
//if your wondering why i havent spammed comments is because learning all of the entire Java Swing has put me mentally dead
