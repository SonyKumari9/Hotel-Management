package hotel_management_system.example.hotel.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hotel_management_system.example.hotel.model.FoodItemModel;
import hotel_management_system.example.hotel.model.OrderEntityModel;
import hotel_management_system.example.hotel.repo.FoodRepository;
import hotel_management_system.example.hotel.repo.OrderRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class RestaurantController {

    @Autowired
    private FoodRepository foodRepo;

    @Autowired
    private OrderRepository orderRepo;

    @GetMapping("/menu")
    public List<FoodItemModel> getMenu() {
        return foodRepo.findAll();
    }

    @PostMapping("/order")
    public ResponseEntity<String> placeOrder(@RequestBody OrderRequest order) {
        OrderEntityModel savedOrder = new OrderEntityModel(order.getCustomerName(), order.getItems(), order.getTotal(), order.getPaymentType());
        orderRepo.save(savedOrder);
        return ResponseEntity.ok("Order placed successfully");
    }

    // DTO
    public static class OrderRequest {
        private String customerName;
        private List<Map<String, Object>> items;
        private int total;
        private String paymentType;
        // getters/setters
		public String getCustomerName() {
			return customerName;
		}
		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}
		public List<Map<String, Object>> getItems() {
			return items;
		}
		public void setItems(List<Map<String, Object>> items) {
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
}
