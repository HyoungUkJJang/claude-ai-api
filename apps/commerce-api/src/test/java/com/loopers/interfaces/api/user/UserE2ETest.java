package com.loopers.interfaces.api.user;

import com.loopers.domain.user.Gender;
import com.loopers.interfaces.api.ApiResponse;
import com.loopers.utils.DatabaseCleanUp;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DisplayName("User E2E 테스트")
class UserE2ETest {

    @Autowired
    TestRestTemplate restTemplate;

    @Autowired
    DatabaseCleanUp databaseCleanUp;

    @AfterEach
    void tearDown() {
        databaseCleanUp.truncateAllTables();
    }

    @Nested
    @DisplayName("회원 가입 API")
    class JoinApi {

        @DisplayName("회원 가입이 성공할 경우, 생성된 유저 정보를 응답으로 반환한다")
        @Test
        void shouldReturnUserInfoWhenJoinSuccess() {
            // arrange
            var request = new UserDto.JoinRequest(
                "user01", "Pass1234!", "홍길동", "1995-01-15", "user@example.com", Gender.MALE
            );

            // act
            var response = restTemplate.exchange(
                "/api/users",
                HttpMethod.POST,
                new HttpEntity<>(request),
                new ParameterizedTypeReference<ApiResponse<UserDto.JoinResponse>>() {}
            );

            // assert
            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
            assertThat(response.getBody()).isNotNull();
            assertThat(response.getBody().meta().result()).isEqualTo(ApiResponse.Metadata.Result.SUCCESS);

            var data = response.getBody().data();
            assertThat(data.id()).isPositive();
            assertThat(data.loginId()).isEqualTo("user01");
            assertThat(data.name()).isEqualTo("홍길동");
            assertThat(data.email()).isEqualTo("user@example.com");
            assertThat(data.gender()).isEqualTo(Gender.MALE);
        }

        @DisplayName("회원 가입 시에 성별이 없을 경우, 400 Bad Request 응답을 반환한다")
        @Test
        void shouldReturn400WhenGenderIsMissing() {
            // arrange
            var request = Map.of(
                "loginId", "user01",
                "password", "Pass1234!",
                "name", "홍길동",
                "birth", "1995-01-15",
                "email", "user@example.com"
            );

            // act
            var response = restTemplate.postForEntity("/api/users", request, ApiResponse.class);

            // assert
            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        }
    }
}