package com.example.webcvtemplate.controller;

import com.example.webcvtemplate.entity.*;
import com.example.webcvtemplate.exception.ResourceNotFoundException;
import com.example.webcvtemplate.model.request.UpsertReviewRequest;
import com.example.webcvtemplate.model.responser.ChatRequest;
import com.example.webcvtemplate.model.responser.ChatResponse;
import com.example.webcvtemplate.service.*;

import com.example.webcvtemplate.service.product.ProductService;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;



import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;


import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@AllArgsConstructor
public class webController {
    private final HttpSession session;

    private final GeminiService geminiService;

    private final UserService userService;

    private final BlogService blogService;

    private final ReviewService reviewService;

    private final ProductService productService;





    @GetMapping("/")
    public String getHomePage(Model model) {
        List<Blog> latestBlogs = blogService.getLatestBlogs(4);
        List<Product>product=productService.getAllProducts();

        model.addAttribute("latestBlogs", latestBlogs);
        model.addAttribute("product", product);
        return "web/index";
    }
//    blog
    @GetMapping("/blogs/{blogCode}")
    public String getBlogDetail(@PathVariable String blogCode, Model model, HttpSession session,RedirectAttributes redirectAttributes,
                                HttpServletRequest request) {
        // Tìm blog theo mã
        Blog blog = blogService.findByBlogCode(blogCode)
                .orElseThrow(() -> new ResourceNotFoundException("Blog không tồn tại"));

        // Lấy danh sách review của blog
        List<Review> reviews = reviewService.getReviewsOfMovie(blogCode);

        // Lấy thông tin người dùng hiện tại từ session
        User user = (User) request.getSession().getAttribute("currentUser");

        if (user == null) {
            // Nếu người dùng chưa đăng nhập, lưu đường dẫn hiện tại để chuyển hướng sau khi đăng nhập
            session.setAttribute("redirectAfterLogin", "/blogs/" + blogCode);
        }
        // Đưa dữ liệu vào model
        model.addAttribute("blog", blog);
        model.addAttribute("reviews", reviews);


        return "web/blog/detailBlog"; // Trả về tên template chi tiết blog
    }
        @PostMapping("/reviews/{blogCode}")
        public String createReview(@PathVariable String blogCode, @ModelAttribute UpsertReviewRequest request,
                                   HttpSession session, HttpServletRequest requestContext, RedirectAttributes redirectAttributes) {
            // Lấy thông tin người dùng từ session
            User currentUser = (User) requestContext.getSession().getAttribute("currentUser");

            if (currentUser == null) {
                // Nếu người dùng chưa đăng nhập, chuyển hướng đến trang đăng nhập
                session.setAttribute("redirectAfterLogin", "/blogs/" + blogCode);
                return "redirect:/dang-nhap";
            }

            // Gọi service để tạo mới đánh giá
            Review review = reviewService.createReview(request, blogCode, currentUser.getUserCode());

            // Chuyển hướng về trang chi tiết blog với thông báo thành công
            redirectAttributes.addFlashAttribute("message", "Đánh giá của bạn đã được đăng thành công.");
            return "redirect:/blogs/" + blogCode;
        }


    @GetMapping("/dang-ky")
    public String getDangKyPage() {
        User user = (User) session.getAttribute("currentUser"); // Lấy thông tin người dùng trong session
        if (user != null) { // Nếu đăng nhập thì chuyển hướng về trang chủ
            return "redirect:/";
        }
        return "web/dang-ky"; // Nếu chưa đăng nhập thì hiển thị trang đăng ký
    }
    @GetMapping("/dang-nhap")
    public String getDangNhapPage() {
        User user = (User) session.getAttribute("currentUser"); // Lấy thông tin người dùng trong session
        if (user != null) { // Nếu đăng nhập thì chuyển hướng về trang chủ
            return "redirect:/";
        }
        return "web/dang-nhap"; // Nếu chưa đăng nhập thì hiển thị trang đăng nhập
    }




    @GetMapping("/editprofile/{user_code}")
    public String editProfile(@PathVariable String user_code,
                              HttpServletRequest request,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        User user = (User) request.getSession().getAttribute("currentUser");

        // Kiểm tra đăng nhập
        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "Vui lòng đăng nhập để sử dụng tính năng này");
            return "redirect:/dang-nhap";
        }

        // Kiểm tra user_code
        if (!user.getUserCode().equals(user_code)) {
            redirectAttributes.addFlashAttribute("error", "Bạn không có quyền truy cập vào trang này");
            return "redirect:/";
        }

        Optional<User> Users = userService.findByUserCode(user_code);
        CVTemplate cvTemplate = (CVTemplate) request.getSession().getAttribute("cvTemplate");

        if (Users.isPresent()) {

            model.addAttribute("user", Users.get());
            model.addAttribute("cvTemplate", cvTemplate); // Trả về null nếu không có CV
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy người dùng");
            return "redirect:/";
        }

        return "web/profile";
    }




//    chat ai


    private List<Message> messages = new ArrayList<>();

    @GetMapping("/chat")
    public String chatai(Model model) {
        model.addAttribute("messages", messages);
        return "web/chat";  // trả về trang chat để render
    }

    // API để xử lý câu hỏi và trả lời
    @PostMapping("/ask")
    @ResponseBody  // Đảm bảo trả về JSON thay vì template
    public ChatResponse ask(@RequestBody ChatRequest chatRequest) {
        messages.add(new Message("user", chatRequest.getQuestion()));

        // Gửi câu hỏi đến Gemini API và nhận câu trả lời
        ChatResponse response = geminiService.getAnswer(chatRequest.getQuestion());

        // Thêm câu trả lời của bot vào danh sách tin nhắn
        messages.add(new Message("bot", response.getAnswer()));

        return response; // Trả về JSON cho frontend
    }
    public static class Message {
        private String sender;
        private String text;

        public Message(String sender, String text) {
            this.sender = sender;
            this.text = text;
        }

        public String getSender() {
            return sender;
        }

        public String getText() {
            return text;
        }
    }
    @GetMapping("/exit")
    public String exit() {
        // Xóa danh sách tin nhắn
        messages.clear();
        return "redirect:/"; // Chuyển hướng lại trang chat sau khi thoát
    }

//    blog hiển thị tại index



}
