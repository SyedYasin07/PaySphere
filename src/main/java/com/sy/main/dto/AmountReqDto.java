package com.sy.main.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class AmountReqDto {

@NotNull(message = "Amount is required")
@DecimalMin(value = "1.00", message = "Amount must be at least ₹1")
@Digits(integer = 9, fraction = 2, message = "Amount must have at most 9 integer digits and 2 decimal places")
private BigDecimal amount;

public AmountReqDto() {}

public BigDecimal getAmount() { return amount; }
public void setAmount(BigDecimal amount) { this.amount = amount; }
}