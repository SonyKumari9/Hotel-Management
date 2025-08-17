package hotel_management_system.example.hotel.model;

import com.google.gson.Gson;
import javax.persistence.*;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "order_item")
public class OrderEntityModel {
    @Id
    @GeneratedValue
    private Long id;
    private String customerName;
    private String items; // JSON string
    private int total;
    private String paymentType;

    public OrderEntityModel() {} // Required by JPA

    public OrderEntityModel(String customerName, List<Map<String, Object>> items, int total, String paymentType) {
        this.customerName = customerName;
        this.items = new Gson().toJson(items);
        this.total = total;
        this.paymentType = paymentType;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getItems() {
		return items;
	}

	public void setItems(String items) {
		this.items = items;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

    
}
