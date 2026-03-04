package com.movie.ticket.booking;

import java.util.ArrayList;
import java.util.List;

public class Theater {
    private String name;
    private List<Show> shows;

    public Theater(String name){
        this.name = name;
        this.shows = new ArrayList<>();
    }

    public void addShow(Show show){
        shows.add(show);
    }

    public void removeShow(Show show){
        shows.remove(show);
    }

    public List<Show> getShows(){
        return shows;
    }
}
