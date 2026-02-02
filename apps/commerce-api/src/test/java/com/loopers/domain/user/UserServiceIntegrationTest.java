package com.loopers.domain.user;

import com.loopers.support.error.CoreException;
import com.loopers.utils.DatabaseCleanUp;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@SpringBootTest
@DisplayName("UserService 통합 테스트")
class UserServiceIntegrationTest {

    @Autowired
    DatabaseCleanUp databaseCleanUp;

    @MockitoSpyBean
    UserRepository userRepository;

    @Autowired
    UserService userService;

    @AfterEach
    void tearDown() {
        databaseCleanUp.truncateAllTables();
    }

    @Nested
    @DisplayName("회원 가입 시")
    class Join {

        @DisplayName("회원 가입시 User 저장이 수행된다")
        @Test
        void shouldSaveUser() {
            // arrange
            String loginId = "user01";
            String password = "Pass1234!";
            String name = "홍길동";
            String birth = "1995-01-15";
            String email = "test@test.com";
            Gender gender = Gender.MALE;

            // act
            User user = userService.join(loginId, password, name, birth, email, gender);

            // assert
            assertThat(user.getId()).isPositive();
            assertThat(user.getLoginId()).isEqualTo(loginId);
            verify(userRepository).save(any(User.class));
        }

        @DisplayName("이미 가입된 ID로 회원가입 시도 시, 실패한다")
        @Test
        void shouldFailWhenLoginIdAlreadyExists() {
            // arrange
            userService.join("user01", "Pass1234!", "홍길동", "1995-01-15", "test@test.com", Gender.MALE);

            // act & assert
            assertThatThrownBy(() ->
                userService.join("user01", "Pass5678!", "김철수", "1990-05-20", "other@test.com", Gender.MALE)
            ).isInstanceOf(CoreException.class);
        }
    }
}