package hotel_management_system.example.hotel.service;

import hotel_management_system.example.hotel.model.User;
import hotel_management_system.example.hotel.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepo userRepo;

    public boolean authenticate(String username, String password) {
        User user = userRepo.findByUsernameAndPassword(username, password);
        return user != null;
    }
}
