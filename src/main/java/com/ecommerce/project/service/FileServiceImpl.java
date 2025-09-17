package com.ecommerce.project.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {

    public String uploadImage(String path, MultipartFile image) throws IOException {
        // 1. Get the file name or original file

        String originalFileName = image.getOriginalFilename();

        // 2. Generate unique file name

        String randomId = UUID.randomUUID().toString();
        String newFileName = randomId.concat(originalFileName.substring(originalFileName.lastIndexOf('.')));
        String filePath = path + File.separator + newFileName;

        // 3. Check if path/folder exists else create

        File folder = new File(path);
        if(!folder.exists()){
            folder.mkdirs();
        }

        // 4. Upload into server

        Files.copy(image.getInputStream(), Paths.get(filePath));

        // 5. Return newFileName

        return newFileName;
    }

}
