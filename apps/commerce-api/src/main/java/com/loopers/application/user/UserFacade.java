package com.loopers.application.user;

import com.loopers.domain.user.Gender;
import com.loopers.domain.user.User;
import com.loopers.domain.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserFacade {

    private final UserService userService;

    public UserInfo join(String loginId, String password, String name, String birth, String email, Gender gender) {
        User user = userService.join(loginId, password, name, birth, email, gender);
        return UserInfo.from(user);
    }
}