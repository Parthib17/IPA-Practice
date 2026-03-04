package com.movie.ticket.booking;
import java.util.*;

public class Show {
    private Movie movie;
    private String showTime;
    private List<Seat> seats;

    public Show(Movie movie, String showTime){
        this.movie = movie;
        this.showTime = showTime;
        this.seats = new ArrayList<>();

        for(int i=1;i<=10;i++){
            if(i<=5){
                seats.add(new Seat(i,SeatType.REGULAR));
            } else{
                seats.add(new Seat(i,SeatType.PREMIUM));
            }
        }
    }

    public void displayAvailableSeats(){
        for(Seat seat : seats){
            if(seat.isAvailable()){
                System.out.print(seat.getSeatNo() + " ");
            }
        }
        System.out.println();
    }

    public Seat getSeatByNumber(int seatNo){
        for(Seat seat : seats){
            if(seat.getSeatNo() == seatNo){
                return seat;
            }
        }
        return null;
    }

    public List<Seat> bookSeats(List<Integer> seatNos){

        List<Seat> bookedSeats = new ArrayList<>();

        for(Integer seatNo : seatNos){
            Seat seat = getSeatByNumber(seatNo);

            if(seat == null || !seat.isAvailable()){
                System.out.println("Seat "+ seatNo + " not available!");
                return null;
            }

            bookedSeats.add(seat);
        }

        for(Seat seat : bookedSeats){
            seat.book();
        }
        return bookedSeats;
    }

    public Movie getMovie(){
        return movie;
    }

}
