package com.loopers.interfaces.api.user;

import com.loopers.application.user.UserInfo;
import com.loopers.domain.user.Gender;

public class UserDto {

    public record JoinRequest(
        String loginId,
        String password,
        String name,
        String birth,
        String email,
        Gender gender
    ) {}

    public record JoinResponse(
        Long id,
        String loginId,
        String name,
        String email,
        Gender gender
    ) {
        public static JoinResponse from(UserInfo info) {
            return new JoinResponse(info.id(), info.loginId(), info.name(), info.email(), info.gender());
        }
    }
}