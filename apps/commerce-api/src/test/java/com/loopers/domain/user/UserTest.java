package com.loopers.domain.user;

import com.loopers.support.error.CoreException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("User 엔티티 단위 테스트")
class UserTest {

    @Nested
    @DisplayName("User 객체 생성 시")
    class CreateUser {

        @DisplayName("ID가 영문 소문자 및 숫자 10자 이내 형식에 맞지 않으면, User 객체 생성에 실패한다")
        @Test
        void shouldFailWhenLoginIdFormatIsInvalid() {
            // arrange & act & assert - 대문자 포함
            assertThatThrownBy(() ->
                User.create("UPPER123", "encryptedPw", "홍길동", "1995-01-15", "test@test.com", Gender.MALE)
            ).isInstanceOf(CoreException.class);

            // 10자 초과
            assertThatThrownBy(() ->
                User.create("abcdefghijk", "encryptedPw", "홍길동", "1995-01-15", "test@test.com", Gender.MALE)
            ).isInstanceOf(CoreException.class);

            // 특수문자 포함
            assertThatThrownBy(() ->
                User.create("user!@#", "encryptedPw", "홍길동", "1995-01-15", "test@test.com", Gender.MALE)
            ).isInstanceOf(CoreException.class);

            // 빈 문자열
            assertThatThrownBy(() ->
                User.create("", "encryptedPw", "홍길동", "1995-01-15", "test@test.com", Gender.MALE)
            ).isInstanceOf(CoreException.class);
        }

        @DisplayName("이메일이 xx@yy.zz 형식에 맞지 않으면, User 객체 생성에 실패한다")
        @Test
        void shouldFailWhenEmailFormatIsInvalid() {
            // arrange & act & assert - @ 없음
            assertThatThrownBy(() ->
                User.create("user01", "encryptedPw", "홍길동", "1995-01-15", "invalidemail", Gender.MALE)
            ).isInstanceOf(CoreException.class);

            // 도메인 없음
            assertThatThrownBy(() ->
                User.create("user01", "encryptedPw", "홍길동", "1995-01-15", "user@", Gender.MALE)
            ).isInstanceOf(CoreException.class);

            // 최상위 도메인 없음
            assertThatThrownBy(() ->
                User.create("user01", "encryptedPw", "홍길동", "1995-01-15", "user@domain", Gender.MALE)
            ).isInstanceOf(CoreException.class);
        }

        @DisplayName("생년월일이 yyyy-MM-dd 형식에 맞지 않으면, User 객체 생성에 실패한다")
        @Test
        void shouldFailWhenBirthFormatIsInvalid() {
            // arrange & act & assert - 하이픈 없는 형식
            assertThatThrownBy(() ->
                User.create("user01", "encryptedPw", "홍길동", "19950115", "test@test.com", Gender.MALE)
            ).isInstanceOf(CoreException.class);

            // 잘못된 형식
            assertThatThrownBy(() ->
                User.create("user01", "encryptedPw", "홍길동", "1995/01/15", "test@test.com", Gender.MALE)
            ).isInstanceOf(CoreException.class);

            // 빈 문자열
            assertThatThrownBy(() ->
                User.create("user01", "encryptedPw", "홍길동", "", "test@test.com", Gender.MALE)
            ).isInstanceOf(CoreException.class);
        }
    }
}