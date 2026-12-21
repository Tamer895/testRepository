public class Room {
    private int number;
    private int seats;
    private boolean booked;

    public Room() {
        this(1, 20, false);
    }

    public Room(int number, int seats, boolean booked) {
        this.setNumber(number);
        this.setSeats(seats);
        this.setBooked(booked);
    }

    public int getNumber() {
        return this.number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getSeats() {
        return this.seats;
    }

    public void setSeats(int seats) {
        if (seats > 0) {
            this.seats = seats;
        } else {
            this.seats = 1;
        }
    }

    public boolean isBooked() {
        return this.booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    public int availableSeats() {
        if (this.booked) {
            return 0;
        }
        return this.seats;
    }

    public void book() {
        this.booked = true;
    }
}