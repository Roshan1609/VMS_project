package com.eval.service;

import com.eval.dto.CreateJobRequest;
import com.eval.dto.JobRespoPageDto;
import com.eval.dto.JobResponse;
import com.eval.exception.ResourceNotFoundException;
import com.eval.mapper.JobMapper;
import com.eval.model.Employer;
import com.eval.model.Job;
import com.eval.repository.JobRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final EmployerService employerService;

    public void addJob(@Valid CreateJobRequest dto, int employerId,String username) {
        Employer employer=employerService.getByUsername(username);

        Job job= JobMapper.mapDtoToEntity(dto);
        job.setEmployer(employer);
        jobRepository.save(job);
    }

    public JobRespoPageDto all(int page, int size) {
        Pageable pageable=PageRequest.of(page, size);
        Page<Job> pages=jobRepository.findAll(pageable);
        List<Job> list=pages.getContent();

        List<JobResponse> data=list.
                stream()
                .map(JobMapper::mapEntitytoDto)
                .toList();
        return new JobRespoPageDto(
                pages.getTotalElements(),
                pages.getTotalPages(),
                data
        );
    }

    public Job getById(int jobId) {
        return jobRepository.findById(jobId)
                .orElseThrow(()->new ResourceNotFoundException("Invalid Job ID..."));
    }
}
