package com.pluralsight;
//step 2 create new java classes
//step 3 set variables and values
// step 4 get constructors
// step 5 set getters and setters returns and sout's
public class Employee {
    //employeeId, //name,// department, //payRate,// hoursWorked
    private int EmployeeId;
    private String employeeName;
    private String department;
    private double payRate;
    private int hoursWorked;

    public Employee(int employeeId, String employeeName, String department, double payRate, int hoursWorked, double totalPay, double regularHours, double overtimeHours) {
        this.EmployeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.payRate = payRate;
        this.hoursWorked = hoursWorked;

    }

    public int getEmployeeId() {
        return EmployeeId;
    }

    public void setEmployeeId(int employeeId) {
        EmployeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getPayRate() {
        return payRate;
    }

    public void setPayRate(double payRate) {
        this.payRate = payRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

//40 hours remainder anything > 40 hours is the overtime

    public double getOvertimeHours() {
        if (hoursWorked > 40) {
            return hoursWorked - 40;
        } else {
            return 0;
        }
    }


    //Modify the Room class to add checkIn(), checkout() and cleanroom()
    //methods to the room.
    //Once a room has been checked in, it should be occupied and marked as dirty.
    //When a guest checks out of a room it must first be cleaned by a housekeeper
    //before another guest can check into the room.
    //Employee
    //Modify the Employee class to add a punchIn and punchOut methods. Each
    //time the employee punches in, we track their start time.
    //When they punch out, we calculate how many hours they have worked and add
    //that time to their hours worked.
    //To keep the math simple for now, each function will take a double as an input
    //argument.
    //punchIn(double time)
    //punchOut(double time)
}

