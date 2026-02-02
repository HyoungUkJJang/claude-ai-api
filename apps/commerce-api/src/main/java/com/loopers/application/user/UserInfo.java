package com.loopers.application.user;

import com.loopers.domain.user.Gender;
import com.loopers.domain.user.User;

public record UserInfo(
    Long id,
    String loginId,
    String name,
    String email,
    Gender gender
) {
    public static UserInfo from(User user) {
        return new UserInfo(user.getId(), user.getLoginId(), user.getName(), user.getEmail(), user.getGender());
    }
}