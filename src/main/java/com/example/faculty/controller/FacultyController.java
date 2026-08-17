package com.example.faculty.controller;

import com.example.faculty.model.Faculty;
import com.example.faculty.repository.FacultyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/faculty")
@CrossOrigin(origins = "*")
public class FacultyController {

    private final FacultyRepository facultyRepository;

    @Autowired
    public FacultyController(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    // API 1: Get All Faculty
    // GET /faculty
    @GetMapping
    public ResponseEntity<List<Faculty>> getAllFaculty() {
        List<Faculty> facultyList = facultyRepository.findAll();
        return new ResponseEntity<>(facultyList, HttpStatus.OK);
    }

    // API 2: Add Faculty
    // POST /faculty
    @PostMapping
    public ResponseEntity<Faculty> addFaculty(@RequestBody Faculty faculty) {
        Faculty savedFaculty = facultyRepository.save(faculty);
        return new ResponseEntity<>(savedFaculty, HttpStatus.CREATED);
    }

    // Additional API: Get Faculty by ID
    // GET /faculty/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Faculty> getFacultyById(@PathVariable int id) {
        Optional<Faculty> facultyOptional = facultyRepository.findById(id);
        return facultyOptional
                .map(faculty -> new ResponseEntity<>(faculty, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Additional API: Update Faculty
    // PUT /faculty/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Faculty> updateFaculty(@PathVariable int id, @RequestBody Faculty facultyDetails) {
        Optional<Faculty> facultyOptional = facultyRepository.findById(id);
        if (facultyOptional.isPresent()) {
            Faculty existingFaculty = facultyOptional.get();
            existingFaculty.setName(facultyDetails.getName());
            existingFaculty.setEmail(facultyDetails.getEmail());
            existingFaculty.setPhoneNumber(facultyDetails.getPhoneNumber());
            existingFaculty.setDepartment(facultyDetails.getDepartment());
            existingFaculty.setDesignation(facultyDetails.getDesignation());
            existingFaculty.setSalary(facultyDetails.getSalary());
            
            Faculty updatedFaculty = facultyRepository.save(existingFaculty);
            return new ResponseEntity<>(updatedFaculty, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Additional API: Delete Faculty
    // DELETE /faculty/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFaculty(@PathVariable int id) {
        if (facultyRepository.existsById(id)) {
            facultyRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
