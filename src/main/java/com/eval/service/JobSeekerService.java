package com.eval.service;

import com.eval.dto.SignUpDto;
import com.eval.enums.Role;
import com.eval.mapper.JobSeekerMapper;
import com.eval.mapper.UserMapper;
import com.eval.model.JobSeeker;
import com.eval.model.User;
import com.eval.repository.JobSeekerRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class JobSeekerService {
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;
    private final JobSeekerRepository jobSeekerRepository;

    public void register(SignUpDto dto) {

        JobSeeker jobSeeker= JobSeekerMapper.mapDtoToEntity(dto);

        User user= UserMapper.mapDtoToEntity(dto);

        user.setRole(Role.SEEKER);
        user.setPassword(passwordEncoder.encode(dto.password()));
        user=userService.save(user);

        jobSeeker.setUser(user);
        jobSeekerRepository.save(jobSeeker);
    }

    public JobSeeker getByUsername(String username) {
        return jobSeekerRepository.findByUserUsername(username);
    }
}
