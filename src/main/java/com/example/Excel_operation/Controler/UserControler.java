package com.example.Excel_operation.Controler;

import com.example.Excel_operation.Entity.UserEntity;
import com.example.Excel_operation.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/hello")
public class UserControler {

    @Autowired
    private UserService userService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Please upload a file.");
        }

        userService.saveDetails(file);
        return ResponseEntity.ok("Data imported successfully!");
    }

    @GetMapping("/fetch")
    public List<UserEntity> getAllUsers()
    {

        return userService.getUsers();
    }

}
