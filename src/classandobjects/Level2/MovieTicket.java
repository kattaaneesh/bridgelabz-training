package classandobjects.Level2;

public class MovieTicket {
    private String movieName;
    private String seatNumber;
    private double price;

    public MovieTicket(String movieName) {
        this.movieName = movieName;
        this.seatNumber = "Not booked";
        this.price = 0;
    }

    public void bookTicket(String seatNumber, double price) {
        if (price > 0 && seatNumber != null && !seatNumber.isEmpty()) {
            this.seatNumber = seatNumber;
            this.price = price;
            System.out.println("Ticket booked successfully");
        } else {
            System.out.println("Invalid booking details");
        }
    }

    public void displayDetails() {
        System.out.println("Movie Name: " + movieName);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Ticket Price: " + price);
    }

    public static void main(String[] args) {
        MovieTicket ticket = new MovieTicket("Avengers");

        ticket.bookTicket("A10", 250);
        ticket.displayDetails();
    }
}