package com.event_management.model;

public class Event {
    private String name;
    private String location;
    private String date;

    public Event(){}

    public Event(String name, String location, String date ){
        this.name = name;
        this.date = date;
        this.location = location;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getLocation(){
        return location;
    }
    public void setLocation(String location){
        this.location = location;
    }

    public String getDate(){
        return date;
    }
    public void setDate(String date){
        this.date = date;
    }

}
