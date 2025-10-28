package com.pluralsight;
//this is what i want to get set and return
//getNumberOfBeds()
//getPrice()
//isOccupied()
//isDirty()
//isAvailable()
// step 1 open intellij
//step 2 new project , create java package , java classes
//step 3 set variables and values
// step 4 get constructors
// step 5 set getters and setters returns and sout's

//public class ,private methods
public class Room {
   private int numberOfBeds;
   private double price;
    private boolean isOccupied;
    private boolean isDirty;
    // highlight
    // generate
    // constructors

    public Room(int numberOfBeds, double price, boolean isOccupied, boolean isDirty) {
        this.numberOfBeds = numberOfBeds;
        this.price = price;
        this.isOccupied = isOccupied;
        this.isDirty = isDirty;
    }

    // highlight
    // generate
    //getters and setters//
    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public boolean isDirty() {
        return isDirty;
    }

    public void setDirty(boolean dirty) {
        isDirty = dirty;
    }
    public boolean isAvailable() {
        return !isOccupied && !isDirty;
    }



    }








