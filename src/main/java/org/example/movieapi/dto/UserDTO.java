package org.example.movieapi.dto;

import lombok.Data;
import org.example.movieapi.enums.Role;

@Data
public class UserDTO {
    private Long id;
    private String userName;
    private Role role;

}
