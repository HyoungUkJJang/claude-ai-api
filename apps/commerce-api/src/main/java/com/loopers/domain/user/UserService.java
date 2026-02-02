package com.loopers.domain.user;

import com.loopers.support.error.CoreException;
import com.loopers.support.error.ErrorType;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
public class UserService {

    private static final int PASSWORD_MIN_LENGTH = 8;
    private static final int PASSWORD_MAX_LENGTH = 16;
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^[a-zA-Z0-9!@#$%^&*()_+\\-=]+$");

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User join(String loginId, String rawPassword, String name, String birth, String email, Gender gender) {
        validatePassword(rawPassword, birth);
        checkDuplicateLoginId(loginId);

        String encryptedPassword = passwordEncoder.encode(rawPassword);
        User user = User.create(loginId, encryptedPassword, name, birth, email, gender);
        return userRepository.save(user);
    }

    private void validatePassword(String rawPassword, String birth) {
        if (rawPassword == null || rawPassword.length() < PASSWORD_MIN_LENGTH || rawPassword.length() > PASSWORD_MAX_LENGTH) {
            throw new CoreException(ErrorType.BAD_REQUEST, "비밀번호는 8~16자여야 합니다.");
        }

        if (!PASSWORD_PATTERN.matcher(rawPassword).matches()) {
            throw new CoreException(ErrorType.BAD_REQUEST, "비밀번호는 영문 대소문자, 숫자, 특수문자(!@#$%^&*()_+-=)만 허용합니다.");
        }

        String birthDate = birth.replace("-", "");
        if (rawPassword.contains(birthDate)) {
            throw new CoreException(ErrorType.BAD_REQUEST, "비밀번호에 생년월일을 포함할 수 없습니다.");
        }
    }

    private void checkDuplicateLoginId(String loginId) {
        userRepository.findByLoginId(loginId).ifPresent(user -> {
            throw new CoreException(ErrorType.CONFLICT, "이미 존재하는 로그인 ID입니다.");
        });
    }
}