package com.bai_03.controller;

import com.bai_03.dto.LogoutRequest;
import com.bai_03.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RefreshTokenService refreshTokenService;

    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            @RequestBody LogoutRequest request) {

        refreshTokenService.logout(
                request.getUserId(),
                request.getDeviceId()
        );

        return ResponseEntity.ok(
                "Logout current device success"
        );
    }

    @PostMapping("/logoutAllDevices")
    public ResponseEntity<String> logoutAllDevices(
            @RequestParam Long userId) {

        refreshTokenService.logoutAllDevices(userId);

        return ResponseEntity.ok(
                "Logout all devices success"
        );
    }
}
