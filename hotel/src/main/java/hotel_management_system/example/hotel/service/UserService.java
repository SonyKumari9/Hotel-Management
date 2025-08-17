package hotel_management_system.example.hotel.service;


import hotel_management_system.example.hotel.model.UserProfileModel;
import hotel_management_system.example.hotel.repo.UserRepository;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
  private final UserRepository userRepo;

  public UserService(UserRepository userRepo) {
    this.userRepo = userRepo;
  }

  public UserProfileModel getUserById(Long id) {
    return userRepo.findById(id).orElse(null);
  }

  public UserProfileModel updateUser(Long id, UserProfileModel updated) {
    Optional<UserProfileModel> optional = userRepo.findById(id);
    if (optional.isPresent()) {
      UserProfileModel user = optional.get();
      user.setName(updated.getName());
      user.setPhone(updated.getPhone());
      user.setAddress(updated.getAddress());
      return userRepo.save(user);
    }
    return null;
  }
  
  
  
  
  
  
  
}
