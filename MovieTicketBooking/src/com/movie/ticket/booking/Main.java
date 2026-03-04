package com.movie.ticket.booking;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Theater theater = new Theater("Mahamaya Talkies");

        Movie movie = new Movie("Doremon",120);
        Show show = new Show(movie, "3 PM");

        theater.addShow(show);

        show.displayAvailableSeats();
        List<Integer> seatToBook = Arrays.asList(2,4,7);

        List<Seat> bookedSeat = show.bookSeats(seatToBook);

        if(bookedSeat != null){
            Booking booking = new Booking(show, bookedSeat);
            booking.printBookingDetails();
        }

        System.out.println("\nAfter Booking:");
        show.displayAvailableSeats();

    }
}