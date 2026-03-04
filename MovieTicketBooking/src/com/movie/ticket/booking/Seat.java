package com.movie.ticket.booking;

public class Seat {
    private int seatNo;
    private SeatType type;
    private boolean isBooked;

    public Seat(int seatNo, SeatType type){
        this.seatNo = seatNo;
        this.type = type;
        this.isBooked = false;
    }

    public int getSeatNo(){
        return seatNo;
    }
    public SeatType getType(){
        return type;
    }

    public boolean isAvailable(){
        if(isBooked == false){
            return true;
        }
        return false;
    }

    public void book(){
        isBooked = true;
    }

    public void cancel(){
        isBooked = false;
    }

}
