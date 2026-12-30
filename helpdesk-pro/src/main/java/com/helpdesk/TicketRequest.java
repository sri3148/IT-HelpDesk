package com.helpdesk;
import jakarta.validation.constraints.*;

public record TicketRequest(
    @NotBlank String name, @NotBlank @Email String email,
    @NotBlank @Size(max = 255) String title, @NotBlank @Size(max = 2000) String description,
    @NotNull Category category, @NotNull Priority priority) {}
