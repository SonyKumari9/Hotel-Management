package hotel_management_system.example.hotel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hotel_management_system.example.hotel.model.VolunteerModel;
import hotel_management_system.example.hotel.service.VolunteerService;

@RestController
@RequestMapping("/api/volunteers")
@CrossOrigin(origins = "*") 
public class VolunteerController {
	
	@Autowired
	private VolunteerService  volservice;
	
	@PostMapping("save")
    public VolunteerModel registerVolunteer(@RequestBody VolunteerModel volunteer) {
        return volservice.saveVolunteer(volunteer);
    }
	

}
