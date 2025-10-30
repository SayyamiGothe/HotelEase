package com.hotel.services;

import com.hotel.entity.Room;
import com.hotel.repository.AdminRepository;
import com.hotel.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoomServiceImpl implements RoomServices{

 @Autowired
 private AdminRepository adminRepository;

   @Autowired
 private RoomRepository roomRepository;

    @Override
    public Room addRoomDetails(Room room,Long adminAadharNumber) {


        //only admin can change the data of the room
        if(adminRepository.findByAdminAadharNumber(adminAadharNumber).isEmpty())
        {
            throw  new IllegalArgumentException("Admin Aadhar no is not present into database");
        }

        Room roomData= roomRepository.save(room);
        return roomData;
    }


}
