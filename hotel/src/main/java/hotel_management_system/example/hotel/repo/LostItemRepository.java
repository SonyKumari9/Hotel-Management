package hotel_management_system.example.hotel.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hotel_management_system.example.hotel.model.LostItemModel;

@Repository
public interface LostItemRepository extends JpaRepository<LostItemModel, Long>{

}
