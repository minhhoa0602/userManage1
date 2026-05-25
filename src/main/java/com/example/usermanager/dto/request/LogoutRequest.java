package com.example.usermanager.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogoutRequest {
        private String username;
        private String password;
}
