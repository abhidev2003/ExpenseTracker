package com.ex.expensetracker.service;

import com.ex.expensetracker.dao.UserRepository;
import com.ex.expensetracker.dto.UserRequestDTO;
import com.ex.expensetracker.dto.UserResponseDTO;
import com.ex.expensetracker.entity.User;
import com.ex.expensetracker.exception.UserException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO){
        if(userRepository.existsByEmail(userRequestDTO.getEmail())){
            throw new UserException("User with the same Email Already Exists");
        }
        User user = new User();
        user.setName(userRequestDTO.getName());
        user.setEmail(userRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
        User savedUser = userRepository.save(user);
        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setUserId(savedUser.getUserId());
        userResponseDTO.setEmail(savedUser.getEmail());
        userResponseDTO.setName(savedUser.getName());
        return userResponseDTO;
    }
    public UserResponseDTO loginUser(UserRequestDTO userRequestDTO){
        User user =userRepository.findByEmail(userRequestDTO.getEmail()).orElseThrow(()->new UserException("User  Not Found"));

        if(passwordEncoder.matches(userRequestDTO.getPassword(),user.getPassword())){
            UserResponseDTO userResponseDTO = new UserResponseDTO();
            userResponseDTO.setName(user.getName());
            userResponseDTO.setEmail(user.getEmail());
            userResponseDTO.setUserId(user.getUserId());
            return userResponseDTO;
        }
        throw new UserException("Password Does Not Match");
    }


}
