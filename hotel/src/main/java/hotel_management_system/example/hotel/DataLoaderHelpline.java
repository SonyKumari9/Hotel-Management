package hotel_management_system.example.hotel;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import hotel_management_system.example.hotel.model.HelplineNumberModel;
import hotel_management_system.example.hotel.repo.HelplineRepository;

@Configuration
public class DataLoaderHelpline {

    @Bean
    public CommandLineRunner loadData(HelplineRepository repo) {
        return args -> {
            if (repo.count() == 0) {
            	repo.save(new HelplineNumberModel("Medical Emergency", "108"));
            	repo.save(new HelplineNumberModel("Police Help", "100"));
            	repo.save(new HelplineNumberModel("Kedarnath Control Room", "01364-XXXXXX"));
            	repo.save(new HelplineNumberModel("Yatra Helpline", "1800-XXX-XXXX"));
            	
            }

        };
    }
}
