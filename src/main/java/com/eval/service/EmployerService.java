package com.eval.service;

import com.eval.dto.EmployeeSignupDto;
import com.eval.enums.Role;
import com.eval.exception.ResourceNotFoundException;
import com.eval.mapper.EmployerMapper;
import com.eval.mapper.UserMapper;
import com.eval.model.Employer;
import com.eval.model.User;
import com.eval.repository.EmployerRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployerService {
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;
    private final EmployerRepository employerRepository;

    public void signup(EmployeeSignupDto dto) {

        Employer employer= EmployerMapper.mapDtotoEntity(dto);
        User user= UserMapper.mapEmpDtoToEntity(dto);
        user.setRole(Role.EMPLOYER);
        user.setPassword(passwordEncoder.encode(dto.password()));

        user=userService.save(user);
        employer.setUser(user);
        employerRepository.save(employer);
    }

    public Employer getById(int employerId) {
        return employerRepository.findById(employerId).orElseThrow(()->new ResourceNotFoundException("Invalid Employer ID.."));
    }

    public Employer getByUsername(String username) {
        return employerRepository.findByUserUsername(username);
    }
}
