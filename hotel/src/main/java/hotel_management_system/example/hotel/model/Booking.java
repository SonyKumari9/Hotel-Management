package hotel_management_system.example.hotel.model;
import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "bookings")
public class Booking {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String packageName;
  private LocalDate date;
  private int guests;

  @ManyToOne
  @JoinColumn(name = "user_id", nullable = true) 
  @JsonBackReference
  private UserProfileModel user;



public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getPackageName() {
	return packageName;
}

public void setPackageName(String packageName) {
	this.packageName = packageName;
}

public LocalDate getDate() {
	return date;
}

public void setDate(LocalDate date) {
	this.date = date;
}

public int getGuests() {
	return guests;
}

public void setGuests(int guests) {
	this.guests = guests;
}

public UserProfileModel getUser() {
	return user;
}

public void setUser(UserProfileModel user) {
	this.user = user;
}

  
}
