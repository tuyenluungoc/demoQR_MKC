package com.example.webcvtemplate.rest;

import com.example.webcvtemplate.entity.CVTemplate;
import com.example.webcvtemplate.service.CVTemplateService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RestController
@RequestMapping("/api/auth/{userCode}")
public class CVTemplateResource {

    @Autowired
    private CVTemplateService cvTemplateService;

    // Phương thức upload file PDF
    @PostMapping("/upload-cv")
    public ResponseEntity<?> uploadCVFile(@PathVariable String userCode, @RequestParam("cv") MultipartFile file, HttpServletRequest request,
                                          RedirectAttributes redirectAttributes) {
        try {
            CVTemplate cvTemplate = cvTemplateService.updateCVFile(userCode, file);
            request.getSession().setAttribute("cvTemplate", cvTemplate);
            redirectAttributes.addFlashAttribute("success", "Cập nhật CV thành công");
            return ResponseEntity.ok(cvTemplate);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi hệ thống: " + e.getMessage());
        }
    }

}
