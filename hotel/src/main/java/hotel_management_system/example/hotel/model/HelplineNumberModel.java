package hotel_management_system.example.hotel.model;

import javax.persistence.*;

@Entity
@Table(name="HelplineNumber")
public class HelplineNumberModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String department;
    private String contactNumber;

    
    public HelplineNumberModel() {}

   
    public HelplineNumberModel(String department, String contactNumber) {
        this.department = department;
        this.contactNumber = contactNumber;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
    
    
    

    
}
