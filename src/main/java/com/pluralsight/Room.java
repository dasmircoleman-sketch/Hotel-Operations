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
    Room room1 = new Room(2, 150.00, false, false); // Available
    Room room2 = new Room(1, 100.00, true, false);  // Occupied
    Room room3 = new Room(3, 200.00, false, true);  // Dirty
    Room room4 = new Room(2, 180.00, true, true);   // Occupied and dirty
    Room room5 = new Room(1, 120.00, false, false); // Available
    Room room6 = new Room(2, 160.00, false, true);
    Room room7 = new Room(1, 90.00, true, false);
    Room room8 = new Room(3, 210.00, false, false);
    Room room9 = new Room(2, 175.00, true, true);
    Room room10 = new Room(1, 110.00, false, true);
    Room room11 = new Room(2, 155.00, false, false);
    Room room12 = new Room(3, 220.00, true, false);
    Room room13 = new Room(1, 95.00, false, false);
    Room room14 = new Room(2, 170.00, true, false);
    Room room15 = new Room(3, 230.00, false, true);

    Room[] rooms = {
            room1, room2, room3, room4, room5,
            room6, room7, room8, room9, room10,
            room11, room12, room13, room14, room15


    }







}
