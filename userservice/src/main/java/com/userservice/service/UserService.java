package com.userservice.service;


import com.userservice.dto.UserRequest;
import com.userservice.dto.UserResponse;
import com.userservice.entity.User;
import com.userservice.exception.DuplicateEmailException;
import com.userservice.exception.UserNotFoundException;
import com.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private  final UserRepository userRepository;

    @Transactional
    public UserResponse createUser(UserRequest request){
        String email = normalizeEmail(request.email());
        if(userRepository.existsByEmail(email)){
            throw new  DuplicateEmailException("user allready exist with email:" + email );
        }

        User user = new User();
        user.setName(request.name().trim());
        user.setEmail(email);
        user.setPhone(request.phone());

        User savedUser = userRepository.save(user);
                return  mapToResponse(savedUser);

    }
    // get all user
    public List<UserResponse> getAllUser(){
        return userRepository
                .findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

     // get User by id


        }
    public UserResponse getUserById(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("user not found by id "+ id ));
        return mapToResponse(user);
    }

    @Transactional
    public  UserResponse updateUser(Long id, UserRequest request){
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("user not found by id "+ id ));
        String email = normalizeEmail(request.email());
        if(userRepository.existsByEmailAndIdNot(email, id)){
            throw new DuplicateEmailException("Email already used by another user: " + email);

        }
        user.setName(request.name().trim());
        user.setEmail(email);
        user.setPhone(request.phone());
        User updateUser = userRepository.save(user);
        return mapToResponse(updateUser);

    }
    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found by id " + id));
        userRepository.delete(user);
    }

    private String normalizeEmail(String email){
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private UserResponse mapToResponse(User user){

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
    }
}
