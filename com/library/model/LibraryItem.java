package com.library.model;

public abstract class LibraryItem {

    private int id;
    private String title;
    private int year;

    public LibraryItem(int year, String title, int id) {
        //coming back here for the 5th time to fix a bug that just caused more bugs is the true coding experience HELP ME IM GOING INSANE
        //using set rather than this is nicer also nicer for my mental health
        setId(id);
        setTitle(title);
        setYear(year);
    }

    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        if(year < 1900){
            throw new IllegalArgumentException("This is not a museum please do not put your old ahh book here thank you.");
        } else if(year > 2026){
            throw new IllegalArgumentException("We do not allow future releases noe i doubt you are from the future. Also to be honest this code will be outdated in a month lol Happy 2027!!! from the future.");
        }
        this.year = year;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        if(title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("To be fair some songs in the modern times have no title like search up xooox in youtube nice music fr. but this is a book so put in a title next time.");
        }
        this.title = title;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        if(id < 0){
            throw new IllegalArgumentException("Need to be a positive number. also was gonna make this String because some id's does have letters in them but i am too unskilled to figure that out in 3 days.");
        }
        this.id = id;
    }

    public abstract String getDetails();
    @Override
    public String toString() {
        return getDetails();
    }

    //Honestly the Alt+Insert shortcut is really good but i feel like im becoming lazier im still gonna use it tho because im lazy
}
