package com.hotel.controller;

import com.hotel.entity.Room;
import com.hotel.services.RoomServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/room")
public class RoomController {

    @Autowired
    private RoomServices roomServices;

    @PostMapping("/add")
    public ResponseEntity<?> addRoom(@RequestBody Room room, @RequestParam Long adminAadharNumber)
    {
        Room roomData= roomServices.addRoomDetails(room,adminAadharNumber);
        return new ResponseEntity<>(roomData, HttpStatus.CREATED);
    }

}
