package hotel_management_system.example.hotel.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hotel_management_system.example.hotel.model.User;
import hotel_management_system.example.hotel.model.UserProfileModel;
@Repository
public interface UserRepo extends JpaRepository<User, String> {
    Optional<User> findByUsername(String username);
    User findByUsernameAndPassword(String username, String password);
	UserProfileModel findByEmail(String email);
    
    //User findByUsername(String username);
    

}

