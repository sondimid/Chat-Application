package com.example.server.service.Impl;

import com.cloudinary.Cloudinary;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.service.CloudinaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CloudinaryServiceImpl implements CloudinaryService {
    private final Cloudinary cloudinary;
    @Override
    public String upload(MultipartFile file, String folder) {
        Map options = new HashMap();
        options.put("folder", folder);
        try {
            Map uploadFile = cloudinary.uploader().upload(file.getBytes(), options);
            String publicId = uploadFile.get("public_id").toString();
            return cloudinary.url().secure(true).generate(publicId);
        } catch (IOException e) {
            throw new AppException(ErrorCode.IMAGE_SIZE_INVALID);
        }
    }
}
