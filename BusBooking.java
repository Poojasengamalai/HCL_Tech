class Bus{
    String startingPoint;
    String dropingPoint;
    float ticketCost;
    int rating;

    public String getStartingPoint() {
        return startingPoint;
    }
    public void setStartingPoint(String startingPoint) {
        this.startingPoint = startingPoint;
    }
    public String getDropingPoint() {
        return dropingPoint;
    }
    public void setDropingPoint(String dropingPoint) {
        this.dropingPoint = dropingPoint;
    }
    public float getTicketCost() {
        return ticketCost;
    }
    public void setTicketCost(float ticketCost) {
        this.ticketCost = ticketCost;
    }
    public int getRating() {
        return rating;
    }
    public void setRating(int rating) {
        this.rating = rating;
    }

    public Bus(String startingPoint, String dropingPoint, float ticketCost, int rating) {
        this.startingPoint = startingPoint;
        this.dropingPoint = dropingPoint;
        this.ticketCost = ticketCost;
        this.rating = rating;
    }
}
public class BusBooking{
    public static void main(String[] args) {
        Bus b1 = new Bus("Namakkal", "Madurai", 400, 4);
        String dropingPoint = b1.getDropingPoint();
        System.out.println(dropingPoint);
    }
}


