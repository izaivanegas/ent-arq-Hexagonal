package org.izai.vanegas.dev.entendiendohexagonal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) for user-related information.
 *
 * Represents a simplified version of a User entity containing
 * only essential fields for transferring data between different
 * layers of the application.
 *
 * This class includes:
 * - An identifier for the user.
 * - The user's name.
 * - The user's email address.
 *
 * The class is annotated with:
 * - @Data: Generates getters, setters, toString, hashCode, and equals methods.
 * - @AllArgsConstructor: Creates a constructor with all fields as parameters.
 * - @NoArgsConstructor: Creates a no-argument constructor.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    private Long id;
    private String name;
    private String email;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
