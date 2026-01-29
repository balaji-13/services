package com.example.userservice.service;

import com.example.userservice.entity.User;
import com.example.userservice.exception.EmailAlreadyExistsException;
import com.example.userservice.exception.PhoneNumberAlreadyExistsException;
import com.example.userservice.exception.UserNotFoundException;
import com.example.userservice.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
        if (userRepository.existsByEmailID(user.getEmailID()))
            throw new EmailAlreadyExistsException("Email ID already exists");
        if (userRepository.existsByPhoneNumber(user.getPhoneNumber()))
            throw new PhoneNumberAlreadyExistsException("Phone number already exists");
        return userRepository.save(user);
    }

    @Override
    public User getUserByID(Long userID) {
        Optional<User> user = userRepository.findById(userID);
        if(user.isPresent())
            return user.get();
        throw new UserNotFoundException("User not found");
    }

    @Override
    public User getUserByName(String username) {
        Optional<User> user = userRepository.findUserByUserName(username);
        if(user.isPresent())
            return user.get();
        throw new UserNotFoundException("User not found");
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
