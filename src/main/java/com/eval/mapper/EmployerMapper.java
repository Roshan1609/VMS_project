package com.eval.mapper;

import com.eval.dto.EmployeeSignupDto;
import com.eval.model.Employer;

public class EmployerMapper {
    public static Employer mapDtotoEntity(EmployeeSignupDto dto) {
        Employer employer=new Employer();
        employer.setCompanyName(dto.CompanyName());
        return employer;
    }
}
