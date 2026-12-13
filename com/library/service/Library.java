package com.library.service;
//having to learn you gotta import these before doing anything because servise is in its own folder annoys me
import com.library.model.Book;
import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Library {
    private final ArrayList<LibraryItem> items;
    private int nextId;

    public Library(){
        items = new ArrayList<>();
        nextId = 1;
    }
    public int newId(){
        return nextId++;
    }

    //time for weirdly complex arraylist managment took me a lot of research and understanding to get the bottom codes right
    public void add(LibraryItem item){
        if(item == null){
            throw new IllegalArgumentException("Something cannot be nothing *surprise pikachu face*");
            //i am that tired
        }
        items.add(item);
        //gotta make sure id doesn't mismatch
        nextId = Math.max(nextId, item.getId() + 1);
    }
    public boolean remove(int id){
        return items.removeIf(item -> item.getId() == id);
    }
    public boolean update(int id, LibraryItem improvedItem){
        if(improvedItem == null || improvedItem.getId() != id){
            //the usual checks
            return false;
        }
        for(int x = 0;x < items.size();x++){
            if(items.get(x).getId() == id){
                items.set(x, improvedItem);
                return true;
            }
        }
        return false;
    }
    public List<LibraryItem> getALL(){
        return new ArrayList<>(items);
    }
    public LibraryItem getUsingId(int id){
        for(int x = 0;x < items.size();x++){
            if(items.get(x).getId() == id){
                return items.get(x);
            }
        }
        return null;
    }
    public List<LibraryItem> search(String keyword){
        List<LibraryItem> arr = new ArrayList<>();
        if(keyword == null){
            keyword = "";
        }
        String Search = keyword.toLowerCase().trim();
        //found out i could just do for(LibraryItem item : items) to loop but i sincerely don't know how it works so im doing the longer one
        for(int x = 0;x < items.size();x++){
            String title = items.get(x).getTitle().toLowerCase(); //waow i wonder how long i can make it without breaking
            String author = "";
            if(items.get(x) instanceof com.library.model.Book){ //still wonder why its not items.get(x).instanceof.com.library.model.Book
                author = ((Book) items.get(x)).getAuthor().toLowerCase();
            }
            if(title.contains(Search)||author.contains(Search)){
                arr.add(items.get(x));
            }
        }
        return arr;
    }
}
//this took the longest and i hate it here except the search method tho that was weirdly simple