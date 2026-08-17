package com.example.faculty.config;

import com.example.faculty.model.Faculty;
import com.example.faculty.repository.FacultyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(FacultyRepository facultyRepository) {
        return args -> {
            if (facultyRepository.count() == 0) {
                List<Faculty> initialFaculty = List.of(
                    // 3 Assistant Professors
                    new Faculty("Dr. Rajesh Kumar", "rajesh.k@college.com", "9876543210", "Computer Science", "Assistant Professor", 60000.0),
                    new Faculty("Priya Sharma", "priya@college.com", "9876543211", "Computer Science", "Assistant Professor", 55000.0),
                    new Faculty("Ananya Roy", "ananya.r@college.com", "9876543212", "Electronics & Comm", "Assistant Professor", 58000.0),
                    
                    // 3 Associate Professors
                    new Faculty("Dr. Vikram Singh", "vikram.s@college.com", "9876543213", "Mechanical Eng", "Associate Professor", 85000.0),
                    new Faculty("Meera Nair", "meera.n@college.com", "9876543214", "Information Tech", "Associate Professor", 82000.0),
                    new Faculty("Suresh Patel", "suresh.p@college.com", "9876543215", "Electrical Eng", "Associate Professor", 80000.0),
                    
                    // 2 Professors
                    new Faculty("Dr. Ramesh Verma", "ramesh.v@college.com", "9876543216", "Computer Science", "Professor", 120000.0),
                    new Faculty("Dr. Sunita Rao", "sunita.r@college.com", "9876543217", "Mathematics", "Professor", 115000.0),
                    
                    // 2 HODs
                    new Faculty("Dr. Amit Joshi", "amit.j@college.com", "9876543218", "Computer Science", "HOD", 140000.0),
                    new Faculty("Dr. Kavita Gupta", "kavita.g@college.com", "9876543219", "Civil Eng", "HOD", 135000.0)
                );

                facultyRepository.saveAll(initialFaculty);
                System.out.println("DataInitializer: Successfully seeded 10 initial faculty records into the database.");
            } else {
                System.out.println("DataInitializer: Database already contains faculty records. Skipping initialization.");
            }
        };
    }
}
