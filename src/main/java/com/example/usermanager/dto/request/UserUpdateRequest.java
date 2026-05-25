package com.example.usermanager.dto.request;
import com.example.usermanager.entity.Departments;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.apache.logging.log4j.message.Message;

@Getter
@Setter
public class UserUpdateRequest {

    @NotBlank(message = "FirstName ko dc de trong")
    private String firstName;

    @NotBlank(message = "lastName ko dc de trong")
    private String lastName;

    @NotBlank(message = "role ko dc de trong")
    private String role;

    private Integer departmentId;


}
