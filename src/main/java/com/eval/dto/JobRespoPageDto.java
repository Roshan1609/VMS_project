package com.eval.dto;

import com.eval.model.Job;

import java.util.List;

public record JobRespoPageDto(
        long totalrecords,
        int totalPages,
        List<JobResponse> data
)
{

}
