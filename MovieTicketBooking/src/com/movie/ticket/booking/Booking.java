package com.movie.ticket.booking;

import java.util.List;

public class Booking {
    private Show show;
    private List<Seat> seats;
    private double totalPrice;

    public Booking(Show show, List<Seat> seats){
        this.show = show;
        this.seats = seats;
        this.totalPrice = calculateTotalPrice();
    }

    private double calculateTotalPrice(){
        double total = 0;
        for(Seat seat : seats){
            if(seat.getType() == SeatType.REGULAR){
                total+=100;
            } else{
                total+=200;
            }
        }
        return total;
    }

    public void printBookingDetails() {
        System.out.println("Booking Confirmed!");
        System.out.println("Movie: " + show.getMovie().getTitle());
        System.out.println("Seats Booked: ");

        for (Seat seat : seats) {
            System.out.print(seat.getSeatNo() + " ");
        }

        System.out.println("\nTotal Price: " + totalPrice);
    }
}
