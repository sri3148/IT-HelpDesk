package com.helpdesk;
import jakarta.validation.constraints.*;

public record StatusRequest(@NotNull Status status, @NotBlank @Size(max = 1000) String note) {}
