package com.scheduler.loask.User;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    @PostMapping("/")
    public ResponseEntity<?> create(@RequestBody UserDTO dto){
        userService.create(dto);
        return ResponseEntity.ok().body(dto.getName());
    }

    @DeleteMapping("/")
    public ResponseEntity<?> delete(@RequestBody UserDTO dto){
        userService.delete(dto);
        return ResponseEntity.ok().body("삭제 성공");
    }
}
