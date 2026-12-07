package carwash;
public class Booking {

    private int bookingId;
    private Customer customer;
    private Vehicle vehicle;
    private Service service;
    private String appointmentTime;
    private String status;

    public Booking(int bookingId, Customer customer, Vehicle vehicle,
                   Service service, String appointmentTime) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.service = service;
        this.appointmentTime = appointmentTime;
        this.status = "Waiting";
    }

    public int getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Service getService() {
        return service;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void cancelBooking() {
        status = "Cancelled";
        System.out.println("Booking Cancelled Successfully.");
    }

    public void displayBooking() {

        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customer);
        System.out.println("Vehicle: " + vehicle);
        System.out.println("Service: " + service);
        System.out.println("Appointment Time: " + appointmentTime);
        System.out.println("Status: " + status);
    }
}
