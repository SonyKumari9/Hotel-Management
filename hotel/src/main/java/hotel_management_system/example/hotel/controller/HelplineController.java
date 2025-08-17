package hotel_management_system.example.hotel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import hotel_management_system.example.hotel.model.HelplineNumberModel;
import hotel_management_system.example.hotel.repo.HelplineRepository;

import java.util.List;

@RestController
@RequestMapping("/api/helplines")
@CrossOrigin("*") // Allow requests from all origins
public class HelplineController {

    @Autowired
    private HelplineRepository helplineRepo;

    @GetMapping("/all")
    public List<HelplineNumberModel> getAllHelplines() {
        return helplineRepo.findAll();
    }
}
