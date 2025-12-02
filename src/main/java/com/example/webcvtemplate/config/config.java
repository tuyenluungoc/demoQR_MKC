//package com.example.webcvtemplate.config;
//
//import com.cloudinary.Cloudinary;
//import com.google.api.client.util.Value;
//import org.springframework.context.annotation.Bean;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class config {
//    @Value ("${cloudinary.cloud_name}")
//    private String cloudName;
//
//    @Value("${cloudinary.api_key}")
//    private String apiKey;
//
//    @Value("${cloudinary.api_secret}")
//    private String apiSecret;
//
//    @Bean
//    public Cloudinary cloudinary() {
//        Map<String, String> config = new HashMap<>();
//        config.put("cloud_name", cloudName);
//        config.put("api_key", apiKey);
//        config.put("api_secret", apiSecret);
//        // Có thể thêm "secure": true nếu bạn muốn luôn dùng HTTPS URLs cho ảnh
//        // config.put("secure", "true");
//        return new Cloudinary(config);
//    }
//}
