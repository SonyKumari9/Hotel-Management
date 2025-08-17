package hotel_management_system.example.hotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hotel_management_system.example.hotel.model.VolunteerModel;
import hotel_management_system.example.hotel.repo.VolunteerRepository;

@Service
public class VolunteerService {
	
    @Autowired
    private VolunteerRepository volunteerrepo;
    
    public VolunteerModel saveVolunteer(VolunteerModel volunteer) {
        return volunteerrepo.save(volunteer);


}
}
