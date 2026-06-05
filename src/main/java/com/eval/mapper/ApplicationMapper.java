package com.eval.mapper;


import com.eval.dto.ApplicationResponse;
import com.eval.model.Application;

public class ApplicationMapper {

    public static ApplicationResponse mapEntitytoDto(Application application) {
        return new ApplicationResponse(
                application.getId(),
                application.getAppliedAt(),
                application.getJob().getTitle(),
                application.getJob().getEmployer().getCompanyName()
        );
    }
}
