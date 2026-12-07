package carwash;

import java.util.ArrayList;

public class OrderDetails {

    private int orderId;
    private Booking booking;
    private ArrayList<Employee> assignedEmployees;
    private double totalCost;

    public OrderDetails(int orderId, Booking booking) {

        this.orderId = orderId;
        this.booking = booking;
        this.assignedEmployees = new ArrayList<>();
        this.totalCost = 0.0;
    }

    public int getOrderId() {
        return orderId;
    }

    public Booking getBooking() {
        return booking;
    }

    public ArrayList<Employee> getAssignedEmployees() {
        return assignedEmployees;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public void assignEmployee(Employee employee) {
        assignedEmployees.add(employee);
        System.out.println("Employee Assigned Successfully.");
    }

    public void calculateTotalCost(double servicePrice) {
        totalCost = servicePrice;
    }

    public void displayOrderDetails() {

        System.out.println("Order ID: " + orderId);

        System.out.println("\nBooking Details:");
        booking.displayBooking();

        System.out.println("\nAssigned Employees:");

        for (int i = 0; i < assignedEmployees.size(); i++) {
            System.out.println(assignedEmployees.get(i));
        }

        System.out.println("Total Cost: " + totalCost);
    }
}
