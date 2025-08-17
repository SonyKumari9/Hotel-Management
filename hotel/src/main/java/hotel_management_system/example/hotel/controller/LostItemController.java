package hotel_management_system.example.hotel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import hotel_management_system.example.hotel.model.LostItemModel;
import hotel_management_system.example.hotel.repo.LostItemRepository;

import java.util.List;

@RestController
@RequestMapping("/api/lostfound")
@CrossOrigin("*")
public class LostItemController {

    @Autowired
    private LostItemRepository lostItemRepo;

    @PostMapping("/submit")
    public ResponseEntity<String> submitLostItem(@RequestBody LostItemModel item) {
    	lostItemRepo.save(item);
        return ResponseEntity.ok("Saved Successfully");
    }

    @GetMapping("/all")
    public List<LostItemModel> getAllLostItems() {
        return lostItemRepo.findAll();
    }
}
