package com.bai_03.dto;

import lombok.Data;

@Data
public class LogoutRequest {

    private Long userId;

    private String deviceId;
}