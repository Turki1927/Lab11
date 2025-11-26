package org.example.blogsystem.Controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.blogsystem.Api.ApiResponse;
import org.example.blogsystem.Model.User;
import org.example.blogsystem.Service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    @GetMapping("/get")
    public ResponseEntity getAllUser(){
        return ResponseEntity.status(200).body(userService.getAllUser());
    }

    @PostMapping("/add")
    public ResponseEntity addUser(@Valid @RequestBody User user, Errors errors){

        if (errors.hasErrors()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors.getFieldError().getDefaultMessage());
        }

        userService.addUser(user);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("User added"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity updateUser(@PathVariable Integer id, @Valid @RequestBody User user, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors.getFieldError().getDefaultMessage());
        }

        boolean isUpdated = userService.updateUser(id, user);

        if(isUpdated){
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("User updated"));
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteUser(@PathVariable Integer id){

        boolean isDeleted = userService.deleteUser(id);

        if(isDeleted){
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("User deleted"));
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("employee not found"));
    }

//1
    @GetMapping("/get-id/{id}")
    public ResponseEntity getById(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getById(id));
    }





















}
