package com.eval.service;

import com.eval.mapper.ApplicationMapper;
import com.eval.dto.ApplicationRespPageDto;
import com.eval.dto.ApplicationResponse;
import com.eval.model.Application;
import com.eval.model.Job;
import com.eval.model.JobSeeker;
import com.eval.repository.ApplicationRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ApplicationService {
    private final JobSeekerService jobSeekerService;
    private final ApplicationRepository applicationRepository;
    private final JobService jobService;

    public ApplicationRespPageDto getAll(int page, int size, String username) {
        JobSeeker jobSeeker=jobSeekerService.getByUsername(username);

        Pageable pageable = PageRequest.of(page,size);
        Page<Application> pages=applicationRepository.getByUsername(username,pageable);

        List<Application> list=pages.getContent();
        List<ApplicationResponse> data=list
                .stream()
                .map(ApplicationMapper::mapEntitytoDto)
                .toList();
        return new ApplicationRespPageDto(
                pages.getTotalElements(),
                pages.getTotalPages(),
                data
        );

    }

    public void addSeekerjob(String username, int jobId) {
        Job job=jobService.getById(jobId);
        JobSeeker jobSeeker=jobSeekerService.getByUsername(username);

        Application application=new Application();
        application.setJob(job);
        application.setJobSeeker(jobSeeker);
        applicationRepository.save(application);
    }
}
