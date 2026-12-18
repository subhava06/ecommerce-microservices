package com.rask.ecom;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.web.bind.annotation.RequestMethod.GET;

@RestController
@RequiredArgsConstructor
//set a base url for all the handler methods
@RequestMapping(value = "/api/users")
public class UserController {


   private final UserService userService;
  @GetMapping
   // @RequestMapping(value = "/api/users" , method = GET)
    public ResponseEntity<List<User>> getAllUsers(){

        return new ResponseEntity<>(userService.fetchAllUsers(),HttpStatus.OK);
        //return ResponseEntity.ok(userService.fetchAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id){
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
    public ResponseEntity<String> createUser(@RequestBody User user){
        userService.addUser(user);
        return ResponseEntity.ok("User added successfully ") ;
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id,
            @RequestBody User updatedUser){

            boolean updated = userService.updateUser(id, updatedUser);

            if(updated)
                return ResponseEntity.ok("User updated successfully!");
            else
                return ResponseEntity.notFound().build();

        }
    }

