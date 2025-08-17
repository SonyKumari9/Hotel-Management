package hotel_management_system.example.hotel.service;

import hotel_management_system.example.hotel.model.Booking;
import hotel_management_system.example.hotel.model.BookingRequest;
import hotel_management_system.example.hotel.model.UserProfileModel;
import hotel_management_system.example.hotel.repo.BookingRepository;
import hotel_management_system.example.hotel.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepo;
    private final UserRepository userRepo;

    public BookingService(BookingRepository bookingRepo, UserRepository userRepo) {
        this.bookingRepo = bookingRepo;
        this.userRepo = userRepo;
    }

    public List<Booking> getBookingsByUserId(Long userId) {
        UserProfileModel user = userRepo.findById(userId).orElse(null);
        return user != null ? bookingRepo.findByUser(user) : List.of();
    }

    public Booking saveBooking(BookingRequest request) {
        Booking booking = new Booking();
        booking.setPackageName(request.getPackageName());
        booking.setGuests(request.getGuests());
        booking.setDate(request.getDate());
        return bookingRepo.save(booking);
    }

    public void saveBookingWithUser(BookingRequest request) {
        // Create and save user profile
        UserProfileModel user = new UserProfileModel();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        user.setUsername(request.getUsername());

        UserProfileModel savedUser = userRepo.save(user);

        // Create and save booking
        Booking booking = new Booking();
        booking.setPackageName(request.getPackageName());
        booking.setDate(request.getDate());
        booking.setGuests(request.getGuests());
        booking.setUser(savedUser); // Link booking to saved user
        booking.setUser(user); 
        bookingRepo.save(booking);
    }
}
