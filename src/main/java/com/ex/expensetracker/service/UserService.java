package com.ex.expensetracker.service;

import com.ex.expensetracker.dao.UserRepository;
import com.ex.expensetracker.dto.UserResponseDTO;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    
}
