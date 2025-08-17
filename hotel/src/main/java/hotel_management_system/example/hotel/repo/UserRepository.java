package hotel_management_system.example.hotel.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hotel_management_system.example.hotel.model.UserProfileModel;


@Repository
public interface UserRepository extends JpaRepository<UserProfileModel, Long> {
	
	UserProfileModel findByEmail(String email); 
	
	UserProfileModel findByUsername(String username);
	
	


}
