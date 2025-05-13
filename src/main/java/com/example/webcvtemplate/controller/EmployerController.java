package com.example.webcvtemplate.controller;


import com.example.webcvtemplate.entity.User;
import com.example.webcvtemplate.model.enums.UserRole;
import com.example.webcvtemplate.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EmployerController {

    @Autowired
    private UserService userService;

    @GetMapping("/dang-tin-tuyen-dung")
    public String checkUserRoleAndRedirect(@SessionAttribute(value = "currentUser", required = false) User currentUser,
                                           RedirectAttributes redirectAttributes) {
        // Nếu người dùng chưa đăng nhập, chuyển hướng đến trang đăng nhập
        if (currentUser == null) {
            redirectAttributes.addFlashAttribute("error", "Vui lòng đăng nhập để sử dụng tính năng này");
            return "redirect:/dang-nhap";
        }

       else {
            // Nếu là nhà tuyển dụng nhưng chưa có thông tin công ty, chuyển đến trang đăng ký công ty
            return "employer/dang-ki";
        }
    }

//    @PostMapping("/submit-form")
//    public String updateToEmployer(@SessionAttribute(value = "currentUser", required = false) User currentUser,
//                                   @RequestParam("position") String position,
//                                   RedirectAttributes redirectAttributes,
//                                   Model model,
//                                   HttpSession session) {
//        if (currentUser != null) {
//            try {
//                // Cập nhật thông tin người dùng trong cơ sở dữ liệu
//                userService.updateUserEmployer(currentUser.getUserCode(), position, UserRole.EMPLOYER);
//
//                // Lấy lại thông tin người dùng sau khi cập nhật từ cơ sở dữ liệu
//                User updatedUser = userService.findByUserCode(currentUser.getUserCode())
//                        .orElseThrow(() -> new IllegalArgumentException("Người dùng không tồn tại"));
//
//                // Cập nhật đối tượng currentUser trong session
//                session.setAttribute("currentUser", updatedUser);
//
//                // Thêm thông báo thành công
//                redirectAttributes.addFlashAttribute("message", "Cập nhật thành công!");
//
//                // Chuyển hướng về trang employer/index
//                return "redirect:/dang-tin-tuyen-dung";
//            } catch (IllegalArgumentException e) {
//                // Nếu có lỗi, thông báo cho người dùng
//                redirectAttributes.addFlashAttribute("error", e.getMessage());
//                return "redirect:/dang-ki";
//            }
//        } else {
//            redirectAttributes.addFlashAttribute("error", "Vui lòng đăng nhập để sử dụng tính năng này");
//            return "redirect:/dang-nhap";
//        }
//    }
}

