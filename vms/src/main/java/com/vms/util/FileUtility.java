package com.vms.util;


import com.vms.exception.FileInvalidExtensionException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.util.List;

@Component
@AllArgsConstructor
public class FileUtility {

    public static void validatefile(MultipartFile file) throws FileNotFoundException {

        if(file.isEmpty()){
            throw new FileNotFoundException("Please select the file to upload....");
        }
        List<String> allowedExts=List.of("png","jpg","jpeg","pdf");
        String filename=file.getOriginalFilename();
        String ext=filename.split("\\.")[1];

        if(!allowedExts.contains(ext))
            throw new FileInvalidExtensionException(ext + " not allowed");
    }
}
