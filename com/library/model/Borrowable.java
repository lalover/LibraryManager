package com.library.model;

public interface Borrowable {

    public void borrow(String name);
    public void returnItem();
    public boolean isBorrowed();
    //dunno why but in codechum the pop up fill is Boolean not boolean for some reason just a random annoyance
    //Tried using and testing Shift+f6 for this part It doesn't work and i had to do it MANUALLY you know how long it took to copy and paste public my fingers emotionally hurt
}
