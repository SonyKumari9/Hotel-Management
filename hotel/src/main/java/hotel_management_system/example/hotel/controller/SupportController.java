package hotel_management_system.example.hotel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hotel_management_system.example.hotel.model.SupportModel;
import hotel_management_system.example.hotel.repo.SupportRepo;

@RestController
@RequestMapping("/support")
@CrossOrigin
public class SupportController {

    @Autowired
    private SupportRepo supportRepo;

    @PostMapping("/submit")
    public ResponseEntity<String> submitIssue(@RequestBody SupportModel issue) {
        supportRepo.save(issue);
        return ResponseEntity.ok("Support request submitted successfully!");
    }
}

