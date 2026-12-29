package com.rask.ecom.service;

import com.rask.ecom.dto.AddressDTO;
import com.rask.ecom.dto.UserResponse;
import com.rask.ecom.repository.UserRepository;
import com.rask.ecom.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;

   // private List<User> userList = new ArrayList<>();
   // private Long nextId = 1L;

//    public UserService(UserRepository userRepo) {
//        this.userRepo = userRepo;
//    }

    public List<UserResponse> fetchAllUsers(){

        return userRepo.findAll().stream()
                .map(this:: mapToUserResponse)
                .collect(Collectors.toList());
    }

    public void addUser(User user){
       // user.setId(nextId++);
          userRepo.save(user);

    }

    private UserResponse mapToUserResponse(User user){

        UserResponse response = new UserResponse();
        response.setFirstName(user.getFirstName());
        response.setId(String.valueOf(user.getId()));
        response.setLastName(user.getLastName());
        response.setPhone(user.getPhone());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());

        //for address of the user
        if(user.getAddress() != null){

            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setZipcode(user.getAddress().getZipcode());
            response.setAddress(addressDTO);
        }

return response;
    }

    public Optional<UserResponse> fetchUser(Long id) {

        return userRepo.findById(id)
                .map(this:: mapToUserResponse);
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
