package com.library.model;

public class Book extends LibraryItem implements Borrowable{

    private String author;
    private String genre;
    private String borrower;
    private boolean isBorrowed;
    //could've been a beautiful line of String sadly mister boolean ruined it everyone hates him just for being different

    //never really thought the arrangement of Parameters would fuck me over this much but here we are
    public Book(int id, String title, String author, int year, String genre) {
        super( year, title, id);
        setAuthor(author);
        setGenre(genre);
        this.isBorrowed = false;
        this.borrower = "";
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if(genre == null || genre.trim().isEmpty()){
            throw new IllegalArgumentException("It would be cool if there was a book with no genre but saldy peaple like to know what their reading so give a proper genre or random gibberish lol too lazy to manually code every genre");
        }
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if(author == null || author.trim().isEmpty()){
            throw new IllegalArgumentException("Just pu anonymous if you don't want your name out there.");
        }
        this.author = author;
    }
    /*
    just found out if you do Alt+Insert -> Constructor -> select none it will automatically make the beginning part for you that couldv'e saved me 5 minutes
    public Book(int year, String title, String id) {
        super(year, title, id);
    }
     */

    public String getBorrower() {
        return borrower;
    }
    //was gonna make setBorrower but we are in the big 2026 anyones name could be anything like 67 Junior. I won't judge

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

    @Override
    public String getDetails() {
        return "Book: "+ getTitle() +"/ Author: "+ author +"/ Year: "+ getYear() +"/ Genre: "+ genre +"/ Status: "+ getStatus();
    }

    @Override
    public boolean isBorrowed() {
        return isBorrowed;
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
