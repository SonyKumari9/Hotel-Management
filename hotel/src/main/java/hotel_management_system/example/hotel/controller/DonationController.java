package hotel_management_system.example.hotel.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



import hotel_management_system.example.hotel.model.DonationModel;
import hotel_management_system.example.hotel.repo.DonationRepo;

@RestController
@RequestMapping("/donation")
@CrossOrigin(origins = "*")
public class DonationController {

    @Autowired
    private DonationRepo donationRepo;

    @PostMapping("/submit")
    public ResponseEntity<?> submitDonation(@RequestBody DonationModel donation) {
        donationRepo.save(donation);
        return ResponseEntity.ok(Map.of("status", "success", "message", "Donation saved successfully"));
    }


    @GetMapping("/all")
    public List<DonationModel> getAllDonations() {
        return donationRepo.findAll();
    }
}
