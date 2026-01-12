package com.sovandy.auth.controller;

import com.sovandy.auth.service.UserService;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/fcm-token")
    public ResponseEntity<Map<String, Object>> saveToken(@RequestBody Map<String, String> body) throws BadRequestException {
        String token = body.get("fcmToken");
        UUID userId = UUID.fromString(body.get("userId"));
        if(token == null){
            throw new BadRequestException("Invalid token");
        }
        if(!this.userService.updateFCMToken(token, userId))
            throw new BadRequestException("Failed to updated token");
        return ResponseEntity.ok(Map.of("message", "Success Update Bro!"));
    }
}
