package com.rask.ecom.service;

import com.rask.ecom.repository.UserRepository;
import com.rask.ecom.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;

   // private List<User> userList = new ArrayList<>();
   // private Long nextId = 1L;

//    public UserService(UserRepository userRepo) {
//        this.userRepo = userRepo;
//    }

    public List<User> fetchAllUsers(){

        return userRepo.findAll();
    }

    public void addUser(User user){
       // user.setId(nextId++);
          userRepo.save(user);

    }

    public Optional<User> fetchUser(Long id) {

        return userRepo.findById(id);
//        for(User user: userList){
//
//            if(user.getId().equals(id))
//                return user;
//        }
//        return null;

//        return userList
//                .stream()
//                .filter(user -> user.getId().equals(id)).findFirst();
    }

    public boolean updateUser(Long id, User updatedUser){

        return userRepo.findById(id)
                .map(existingUser -> {
                    existingUser.setFirstName(updatedUser.getFirstName());
                    existingUser.setLastName(updatedUser.getLastName());
                    userRepo.save(existingUser);
                    return true;
                }).orElse(false);

    }
}
