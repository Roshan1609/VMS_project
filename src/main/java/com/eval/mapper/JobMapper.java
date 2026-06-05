package com.eval.mapper;

import com.eval.dto.CreateJobRequest;
import com.eval.dto.JobResponse;
import com.eval.model.Job;

public class JobMapper {
    public static Job mapDtoToEntity(CreateJobRequest dto) {
        Job job=new Job();
        job.setTitle(dto.title());
        job.setDescription(dto.description());
        job.setLocation(dto.location());
        job.setSalary(dto.salary());
        return job;
    }


    public static JobResponse mapEntitytoDto(Job job) {
        return new JobResponse(
                job.getId(),
                job.getTitle(),
                job.getLocation(),
                job.getSalary(),
                job.getEmployer().getCompanyName()
        );
    }
}
