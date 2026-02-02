package com.loopers.interfaces.api.user;

import com.loopers.application.user.UserFacade;
import com.loopers.application.user.UserInfo;
import com.loopers.interfaces.api.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserFacade userFacade;

    @PostMapping
    public ApiResponse<UserDto.JoinResponse> join(@RequestBody UserDto.JoinRequest request) {
        UserInfo info = userFacade.join(
            request.loginId(),
            request.password(),
            request.name(),
            request.birth(),
            request.email(),
            request.gender()
        );
        return ApiResponse.success(UserDto.JoinResponse.from(info));
    }
}