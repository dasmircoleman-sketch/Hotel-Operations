package com.pluralsight;


    //step 2 Create java classes
    //step 3 set variables and values
    // step 4 get constructors
    // step 5 set getters and setters returns and sout's

    // these are the values i want to get, set and return
    //getRoomType()
    //setRoomType(String roomType)
    //getPrice()
    //getNumberOfNights()
    //setNumberOfNights(int numberOfNights)
    //isWeekend()
    //setIsWeekend(boolean isWeekend)
    //getReservationTotal()
    public class Reservation {

        private String roomType;
        private double price;
        private int numberOfNights;
        private boolean isWeekend;
        private double reservationTotal;



        //highlight//generate//constructors
        public Reservation(String roomType, double price, int numberOfNights, boolean isWeekend, double reservationTotal) {
            this.roomType = roomType;
            this.price = price;
            this.numberOfNights = numberOfNights;
            this.isWeekend = isWeekend;
            this.reservationTotal = reservationTotal;
        }
        //highlight//generate// getters and setters
        public String getRoomType() {
            return roomType;
        }

        public void setRoomType(String roomType) {
            this.roomType = roomType;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getNumberOfNights() {
            return numberOfNights;
        }

        public void setNumberOfNights(int numberOfNights) {
            this.numberOfNights = numberOfNights;
        }

        public boolean isWeekend() {
            return isWeekend;
        }

        public void setWeekend(boolean weekend) {
            isWeekend = weekend;
        }

        public double getReservationTotal() {
            return reservationTotal;
        }

        public void setreservationTotal(double reservationTotal) {
            this.reservationTotal = reservationTotal;
        }


        // Derived getter for total reservation cost
        public double getreservationTotal() {
            return getPrice() * numberOfNights;
        }
    }



}
