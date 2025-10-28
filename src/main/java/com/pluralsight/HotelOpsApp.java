package com.pluralsight;

public class HotelOpsApp {
    public static void main(String[] args) {

        Room room1 = new Room(2, 150.00, false, false); // Available
        Room room2 = new Room(1, 100.00, true, false);  // Occupied
        Room room3 = new Room(3, 200.00, false, true);  // Dirty
        Room room4 = new Room(2, 180.00, true, true);   // Occupied and dirty
        Room room5 = new Room(1, 120.00, false, false); // Available
        Room room6 = new Room(2, 160.00, false, true);//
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
                room11, room12, room13, room14, room15};
        if (room1.isAvailable()) {
            System.out.println("room is available");
        } else {
            System.out.println("Sorry room is not available");
        }
        if (room2.isAvailable()) {
            System.out.println(" Room 2 is available ");
        } else {
            System.out.println("Room 2 is not available");
        }
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i].isAvailable()) {
                System.out.println("room is available");
            } else {
                System.out.println("Sorry room is not available");
            }
        }
        Employee employee1 = new Employee(111,"eric","tech",16.00f,45,16.00,40,5);
        Employee[] employees ={ employee1
        };
        if ( employee1.getOvertimeHours( ) >0 ){
            System.out.println("overtime hours worked" + employee1.getOvertimeHours());
        }
        System.out.println(employee1.getOvertimeHours());
        System.out.println(employee1.getEmployeeName());
    }


    }



