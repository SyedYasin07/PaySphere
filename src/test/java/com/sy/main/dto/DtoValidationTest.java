package com.sy.main.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class DtoValidationTest {
    private static Validator validator;

    @BeforeAll
    static void setup() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void regReqDto_valid_noViolations() {
        RegReqDTO dto = validReg();
        assertThat(validator.validate(dto)).isEmpty();
    }

    @Test
    void regReqDto_blankEmail_violation() {
        RegReqDTO dto = validReg();
        dto.setEmail("");
        assertThat(validator.validate(dto))
            .anyMatch(cv -> cv.getPropertyPath().toString().equals("email"));
    }

    @Test
    void regReqDto_invalidPhone_violation() {
        RegReqDTO dto = validReg();
        dto.setPhone("12345");
        assertThat(validator.validate(dto))
            .anyMatch(cv -> cv.getPropertyPath().toString().equals("phone"));
    }

    @Test
    void regReqDto_shortPassword_violation() {
        RegReqDTO dto = validReg();
        dto.setPassword("abc");
        assertThat(validator.validate(dto))
            .anyMatch(cv -> cv.getPropertyPath().toString().equals("password"));
    }

    @Test
    void amountReqDto_valid_noViolations() {
        AmountReqDto dto = new AmountReqDto();
        dto.setAmount(new BigDecimal("500.00"));
        assertThat(validator.validate(dto)).isEmpty();
    }

    @Test
    void amountReqDto_zero_violation() {
        AmountReqDto dto = new AmountReqDto();
        dto.setAmount(BigDecimal.ZERO);
        assertThat(validator.validate(dto))
            .anyMatch(cv -> cv.getPropertyPath().toString().equals("amount"));
    }

    @Test
    void amountReqDto_null_violation() {
        AmountReqDto dto = new AmountReqDto();
        assertThat(validator.validate(dto))
            .anyMatch(cv -> cv.getPropertyPath().toString().equals("amount"));
    }

    private RegReqDTO validReg() {
        RegReqDTO dto = new RegReqDTO();
        dto.setFirstName("Syed");
        dto.setLastName("Yasin");
        dto.setEmail("syed@example.com");
        dto.setPassword("Secret123");
        dto.setPhone("9876543210");
        dto.setDateOfBirth(LocalDate.of(2000, 1, 1));
        dto.setGender("Male");
        return dto;
    }
}