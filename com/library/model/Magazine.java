package com.library.model;

public class Magazine extends LibraryItem implements Borrowable {

    private int issueNum;
    private boolean isBorrowed;
    private String borrower;

    //Finally used Alt+Insert->constructor corrctly
    public Magazine(int id, String title, int year, int issueNum) {
        super(year, title, id);
        setIssueNum(issueNum);
        isBorrowed = false;
        borrower = "";
    }

    public int getIssueNum(){
        return issueNum;
    }
    public void setIssueNum(int issueNum) {
        if(issueNum < 1){
            throw new IllegalArgumentException("We hate NEGAtives here!!!");
        }
        this.issueNum = issueNum;
    }

    public String getBorrower() {
        return borrower;
    }

    //if you couldn't tell i just copy and pasted every @Override from Book.java >:D

    public String getStatus(){
        return isBorrowed ? "Borrowed" : "Available";
    }

    @Override
    public void returnItem() {
        if(!isBorrowed){
            throw new IllegalArgumentException("Can't really return something that was never borrowed in the first place.");
        }
        isBorrowed = false;
        borrower = "";
    }

    @Override
    public void borrow(String name) {
        if(isBorrowed){
            throw new IllegalArgumentException("Someone already is borrowing it.");
        }
        isBorrowed = true;
        borrower = name;
    }

    //of course i wasn't stupid enough to leave Book, author and genre here I absolutely didn't just found out after looking at the errors and thinking how stupid i was for mindlessly copy and paste everything from book.java :D

    @Override
    public String getDetails() {
        return "Magazine: "+ getTitle() +"/ Issue: "+ issueNum +"/ Year: "+ getYear() +"/ Status: "+ getStatus();
    }

    //just found out how weird method name and variable name being the same looks weird oh well
    @Override
    public boolean isBorrowed() {
        return isBorrowed;
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
