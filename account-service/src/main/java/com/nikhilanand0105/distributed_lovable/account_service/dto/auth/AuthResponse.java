package com.nikhilanand0105.distributed_lovable.account_service.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user
) {

}
