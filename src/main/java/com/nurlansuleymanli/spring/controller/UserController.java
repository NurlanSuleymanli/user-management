package com.nurlansuleymanli.spring.controller;


import com.nurlansuleymanli.spring.dto.UserDto;
import com.nurlansuleymanli.spring.service.UserService;
import lombok.AccessLevel;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Data
public class UserController {

    UserService userService;



    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody UserDto userDto){return userService.addUser(userDto);}

    @PostMapping("/login")
    public ResponseEntity<?> userLogin(@RequestBody UserDto userDto){
        return userService.userLogin(userDto);
    }

    @PutMapping("/{id}/unlock")
    public ResponseEntity<?> unlockUser(@PathVariable Long id){
        return userService.unlockUser(id);
    }



}
