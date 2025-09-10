package com.Assesment.Backend.Controller;

import com.Assesment.Backend.Service.LibraryService;
import com.Assesment.Backend.DataModels.Borrower;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/borrowers")
public class BorrowerController {
    
    @Autowired
    private LibraryService libraryService;

    @PostMapping
    public ResponseEntity<?> registerBorrower(@Valid @RequestBody Borrower borrower) {
        try {
            Borrower savedBorrower = libraryService.registerBorrower(borrower);
            return new ResponseEntity<>(savedBorrower, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public List<Borrower> getAllBorrowers() {
        return libraryService.getAllBorrowers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBorrowerById(@PathVariable Long id) {
        return libraryService.getBorrowerById(id)
                .map(borrower -> new ResponseEntity<>(borrower, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}