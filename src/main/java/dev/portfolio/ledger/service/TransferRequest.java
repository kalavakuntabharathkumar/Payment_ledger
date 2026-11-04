package dev.portfolio.ledger.service;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record TransferRequest(@NotBlank String debitAccount, @NotBlank String creditAccount,
 @NotNull @DecimalMin(value="0.0001") BigDecimal amount) {}
