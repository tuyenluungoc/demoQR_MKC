package com.example.webcvtemplate.service;

import com.example.webcvtemplate.entity.CVTemplate;
import com.example.webcvtemplate.entity.User;
import com.example.webcvtemplate.repository.CVTemplateRepository;
import com.example.webcvtemplate.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class CVTemplateService {

    @Autowired
    private CVTemplateRepository cvTemplateRepository;

    @Autowired
    private UserRepository userRepository;

    private final String UPLOAD_DIR = "uploads";  // Đường dẫn thư mục chứa file PDF

    // Phương thức lưu file PDF vào thư mục và cập nhật vào cơ sở dữ liệu
    public CVTemplate updateCVFile(String userCode, MultipartFile file) throws IOException {
        // Kiểm tra user tồn tại
        Optional<User> optionalUser = userRepository.findById(userCode);
        if (optionalUser.isEmpty()) {
            throw new IllegalArgumentException("User không tồn tại với mã: " + userCode);
        }
        User user = optionalUser.get();

        // Kiểm tra CVTemplate đã tồn tại hay chưa
        Optional<CVTemplate> optionalCVTemplate = cvTemplateRepository.findByUser_UserCode(userCode);

        // Đường dẫn thư mục lưu tệp
        Path dirPath = Paths.get(System.getProperty("user.dir"), "uploads", userCode);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath); // Tạo thư mục nếu chưa tồn tại
        }

        // Đường dẫn lưu tệp mới
        String fileName = UUID.randomUUID().toString() + ".pdf";
        Path filePath = dirPath.resolve(fileName);

        // Lưu tệp mới
        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
        }

        // Cập nhật hoặc tạo mới CVTemplate
        CVTemplate cvTemplate;
        if (optionalCVTemplate.isPresent()) {
            // Cập nhật CV hiện tại
            cvTemplate = optionalCVTemplate.get();

            // Xóa tệp CV cũ nếu có
            Path oldFilePath = Paths.get(cvTemplate.getFilePath());
            if (Files.exists(oldFilePath)) {
                Files.delete(oldFilePath);
            }

            // Cập nhật thông tin CV mới
            cvTemplate.setFilePath(filePath.toString());
            cvTemplate.setUpdatedAt(LocalDateTime.now());
        } else {
            // Tạo CV mới
            cvTemplate = new CVTemplate();
            cvTemplate.setCvCode("cv" + String.format("%05d", (int) (Math.random() * 100000)));
            cvTemplate.setFilePath(filePath.toString());
            cvTemplate.setCreatedAt(LocalDateTime.now());
            cvTemplate.setUpdatedAt(LocalDateTime.now());
            cvTemplate.setUser(user);
        }

        // Lưu vào cơ sở dữ liệu
        return cvTemplateRepository.save(cvTemplate);
    }

    public CVTemplate getCVByUserCode(String userCode) {
        // Kiểm tra user tồn tại
        Optional<User> optionalUser = userRepository.findById(userCode);
        if (optionalUser.isEmpty()) {
            throw new IllegalArgumentException("User không tồn tại với mã: " + userCode);
        }

        // Lấy CV liên kết với user, nếu không có CV thì trả về null
        return cvTemplateRepository.findByUser_UserCode(userCode).orElse(null);
    }



}
