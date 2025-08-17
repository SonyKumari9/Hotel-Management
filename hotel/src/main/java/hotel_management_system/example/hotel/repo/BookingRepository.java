package hotel_management_system.example.hotel.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hotel_management_system.example.hotel.model.Booking;
import hotel_management_system.example.hotel.model.UserProfileModel;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
	  List<Booking> findByUser(UserProfileModel user);
	  
	  List<Booking> findByUserId(Long userId);

	}
