package com.eval.mapper;

import com.eval.dto.EmployeeSignupDto;
import com.eval.dto.SignUpDto;
import com.eval.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public static User mapDtoToEntity(SignUpDto dto) {
        User user=new User();
        user.setUsername(dto.username());
        return user;
    }

    public static User mapEmpDtoToEntity(EmployeeSignupDto dto) {
        User user=new User();
        user.setUsername(dto.username());
        return user;
    }
}
