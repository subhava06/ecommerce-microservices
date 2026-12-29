package com.rask.ecom.controller;

import com.rask.ecom.dto.UserRequest;
import com.rask.ecom.dto.UserResponse;
import com.rask.ecom.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
//set a base url for all the handler methods
@RequestMapping(value = "/api/users")
public class UserController {


   private final UserService userService;
  @GetMapping
   // @RequestMapping(value = "/api/users" , method = GET)
    public ResponseEntity<List<UserResponse>> getAllUsers(){

        return new ResponseEntity<>(userService.fetchAllUsers(),HttpStatus.OK);
        //return ResponseEntity.ok(userService.fetchAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id){
//        User user = userService.fetchUser(id);
//
//        if(user == null)
//            return ResponseEntity.notFound().build();
//        return ResponseEntity.ok(user);

        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(()-> ResponseEntity.notFound().build());
    }


    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest){
        userService.addUser(userRequest);
        return ResponseEntity.ok("User added successfully ") ;
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id,
            @RequestBody UserRequest updatedUserRequest){

            boolean updated = userService.updateUser(id, updatedUserRequest);

            if(updated)
                return ResponseEntity.ok("User updated successfully!");
            else
                return ResponseEntity.notFound().build();

        }
    }

