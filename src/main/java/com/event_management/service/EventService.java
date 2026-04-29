package com.event_management.service;


import com.event_management.model.Event;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EventService {
    private List<Event> events = new ArrayList<>();

    public void addEvent(Event event){
        events.add(event);
    }

    public List<Event> getAllEvent(){
        return events;
    }

}
