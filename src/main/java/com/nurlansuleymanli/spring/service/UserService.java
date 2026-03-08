package com.nurlansuleymanli.spring.service;


import com.nurlansuleymanli.spring.dto.UserDto;
import com.nurlansuleymanli.spring.entity.UserEntity;
import com.nurlansuleymanli.spring.exception.*;
import com.nurlansuleymanli.spring.mapper.UserMapperImpl;
import com.nurlansuleymanli.spring.repository.UserRepository;
import com.nurlansuleymanli.spring.response.UserResponse;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {

     UserRepository userRepository;
     UserResponse userResponse;
     UserMapperImpl userMapper;


    public ResponseEntity<?> addUser(@Valid UserDto userDto) {
        try {

            if (userRepository.findByUsername(userDto.getUsername()).isPresent()) {
                throw new UserAlreadyTakenException("Username is taken!");
            }

            if (userRepository.findByEmail(userDto.getEmail()).isPresent()) {
                throw new EmailAlreadyUsedException("Email is taken!");
            }

            userRepository.save(userMapper.UserDtoToEntity(userDto));
            userResponse.setMessage("User added successfully!");
            return ResponseEntity.ok(userResponse.getMessage());
        } catch (UserAlreadyTakenException | EmailAlreadyUsedException e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }


    }

    public ResponseEntity<?> userLogin(@Valid UserDto userDto) {

        try {

            UserEntity user = userRepository.findByUsername(userDto.getUsername()).orElseThrow(() -> new UserNotFoundException("User not found!"));

            if (userRepository.findByUsername(userDto.getUsername()).isEmpty()) {
                throw new UserNotFoundException("User not found!");
            }

            if (user.getLoginAttempts()>=3) {
                userRepository.lockedLoginAttempts(userDto.getUsername());
                throw new UserLockedException("User ID:" +user.getId()+ "\nUser is locked!");
            }
            if(user.getPassword().equals(userDto.getPassword())) {
                userRepository.updateLoginAttempts(userDto.getUsername());
                return ResponseEntity.ok("Login is successfully!");
            }
            else{
                userRepository.incrementLoginAttempts(userDto.getUsername());
                throw new WrongPasswordException("Password is incorrect!");
            }

        } catch (UserNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

        }

        catch (UserLockedException | WrongPasswordException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }


    }


    public ResponseEntity<?> unlockUser(Long id){

        try {
            if(userRepository.findById(id).isEmpty()){
                throw new UserNotFoundException("User not found!");
            }

             userRepository.updateLoginAttempts(id);
            return ResponseEntity.ok().build();


        }
        catch (UserNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }


}
