package com.example.demo.Service;

import com.example.demo.dto.CustomerResponse;
import com.example.demo.dto.UserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
     public UserService(UserRepository userRepository){
         this.userRepository = userRepository;
     }
     @Transactional
    public UserResponse saveUser(UserRequest request){
         User user=request.toEntity();
         return UserResponse.toUserEntity(
                 userRepository.save(user)
         );
     }
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserResponse::toUserEntity)
                .toList();
    }
    @Transactional(readOnly = true)
    public UserResponse getUserById(Integer id) {

        User user = findUserOrThrow(id);

        return UserResponse.toUserEntity(user);
    }
    @Transactional(readOnly = true)
    public UserResponse updateUser( Integer id, UserRequest request){
         User existingUser= findUserOrThrow(id);
         existingUser.setFullName(request.fullName());
         existingUser.setEmail(request.email());
         existingUser.setPhone(request.phone());
         return UserResponse.toUserEntity(
                 userRepository.save(existingUser)
         );
    }
    @Transactional
    public void deleteUser(Integer id){
         User existingUser= findUserOrThrow(id);
         userRepository.delete(existingUser);
    }
    private User findUserOrThrow(Integer id){
         return userRepository.findById(id)
                 .orElseThrow(() -> new ResponseStatusException(
                         HttpStatus.NOT_FOUND,
                         "User not Found: " + id
                 ));
    }

}
