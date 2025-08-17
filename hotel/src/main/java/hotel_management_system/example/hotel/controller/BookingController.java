package hotel_management_system.example.hotel.controller;

import hotel_management_system.example.hotel.model.Booking;
import hotel_management_system.example.hotel.model.BookingRequest;
import hotel_management_system.example.hotel.service.BookingService;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/user/{userId}")
    public List<Booking> getBookingsByUser(@PathVariable Long userId) {
        return bookingService.getBookingsByUserId(userId);
    }

    @PostMapping("/book")
    public ResponseEntity<Map<String, String>> createBooking(@RequestBody BookingRequest request) {
        try {
            bookingService.saveBookingWithUser(request);

           
            return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "Booking successful!"
            ));
        } catch (Exception e) {
            e.printStackTrace();

           
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "status", "error",
                "message", "Booking failed: " + e.getMessage()
            ));
        }
    }
}
