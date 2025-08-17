package hotel_management_system.example.hotel.controller;


import org.springframework.web.bind.annotation.*;

import hotel_management_system.example.hotel.model.User;
import hotel_management_system.example.hotel.model.UserProfileModel;
import hotel_management_system.example.hotel.service.UserService;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping("/{id}")
  public UserProfileModel getUser(@PathVariable Long id) {
    return userService.getUserById(id);
  }

  @PostMapping("/update/{id}")
  public UserProfileModel updateUser(@PathVariable Long id, @RequestBody UserProfileModel profile) {
    return userService.updateUser(id, profile);
  }
  
  
  
  

  
  
}
