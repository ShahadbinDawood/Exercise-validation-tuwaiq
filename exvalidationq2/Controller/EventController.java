package com.example.exvalidationq2.Controller;

import com.example.exvalidationq2.Model.Event;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {
    ArrayList<Event> events = new ArrayList<>();
    @GetMapping("/get")
    public ResponseEntity<?> getEvent (){

        return ResponseEntity.status(200).body(events);
    }
    @PostMapping("/add")
    public ResponseEntity<?> addEvent(@RequestBody @Valid Event event , Errors errors ){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        events.add(event);
        return ResponseEntity.status(200).body("Event added successfully");

    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable String id ,@RequestBody @Valid Event event , Errors errors ){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getID().equals(id)){
                events.set(i,event);
                return ResponseEntity.status(200).body("Event Updated successfully ");
            }
        }
        return ResponseEntity.status(400).body("Event Not found !");

    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable String id ){
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getID().equals(id)){
                events.remove(i);
                return ResponseEntity.status(200).body("Event deleted successfully ");
            }
        }
        return ResponseEntity.status(400).body("Event Not found !");
    }

    @PutMapping("/change-capacity/{id}/{capacity}")
    public ResponseEntity<?> changeCapacity(@PathVariable String id ,@PathVariable  int capacity) {

        for (Event e : events){
            if(e.getID().equals(id)){
                if(capacity>=25){
                e.setCapacity(capacity);
                return ResponseEntity.status(200).body("Event capacity changed successfully ");}
                else return ResponseEntity.status(400).body("capacity should be more than 25");
            }
        }return  ResponseEntity.status(400).body("Event Not found !");
    }
    @GetMapping("/search-ID/{id}")
    public  ResponseEntity<?> searchByID (@PathVariable String id ){
        for (Event e : events){
            if(e.getID().equals(id)){
                return ResponseEntity.status(200).body(e);
            }
        }return ResponseEntity.status(400).body("Event Not found !");
    }

}
