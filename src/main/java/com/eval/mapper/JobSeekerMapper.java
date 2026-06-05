package com.eval.mapper;

import com.eval.dto.SignUpDto;
import com.eval.model.JobSeeker;
import org.springframework.stereotype.Component;

@Component
public class JobSeekerMapper {

    public static JobSeeker mapDtoToEntity(SignUpDto dto) {
        JobSeeker jobSeeker=new JobSeeker();
        jobSeeker.setName(dto.name());
        jobSeeker.setResumeSummary(dto.resumeSummary());
        return jobSeeker;
    }
}
