package com.example.Registrationdemo.controller;

import com.example.Registrationdemo.model.Student;
import com.example.Registrationdemo.repository.StudentRepository;
import com.example.Registrationdemo.service.OtpMailService;
import com.example.Registrationdemo.service.OtpService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private StudentRepository repo;

    @Autowired
    private OtpService otpService;

    @Autowired
    private OtpMailService mailService;

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/course")
    public String course() {
        return "course";
    }

    @GetMapping("/aboutus")
    public String aboutus() {
        return "aboutus";
    }

    @GetMapping("/contactus")
    public String contactus() {
        return "contactus";
    }

    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Student student, Model m) {

        if (repo.existsByEmail(student.getEmail())) {
            m.addAttribute("msg", "Email already exists!");
            return "register";
        }

        student.setVerified(0);
        repo.save(student);

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model m) {

        Student user = repo.findByEmail(email);

        if (user == null) {
            m.addAttribute("msg", "User not found");
            return "login";
        }

        if (user.getVerified() == 0) {
            m.addAttribute("msg", "Verify email first");
            return "login";
        }

        if (!password.equals(user.getPassword())) {
            m.addAttribute("msg", "Wrong password");
            return "login";
        }

        session.setAttribute("user", user);
        return "redirect:/dashboard";
    }

    @GetMapping("/emailverify")
    public String emailPage() {
        return "emailverification";
    }

    @PostMapping("/emailverify")
    public String sendOtp(@RequestParam String email,
                          HttpSession session,
                          Model m) {

        Student user = repo.findByEmail(email);

        if (user == null) {
            m.addAttribute("msg", "Email not found");
            return "emailverification";
        }

        String otp = otpService.generateOtp();

        user.setOtp(otp);
        repo.save(user);

        mailService.sendOtp(email, "OTP", "Your OTP: " + otp);

        session.setAttribute("email", email);

        return "verifyotp";
    }

    @PostMapping("/verifyotp")
    public String verifyOtp(@RequestParam String otp,
                            HttpSession session,
                            Model m) {

        String email = (String) session.getAttribute("email");

        if (email == null) {
            return "redirect:/login";
        }

        Student user = repo.findByEmail(email);

        if (user != null && otp.equals(user.getOtp())) {

            user.setVerified(1);
            user.setOtp(null);
            repo.save(user);

            return "setpassword";
        }

        m.addAttribute("msg", "Invalid OTP");
        return "verifyotp";
    }

    @GetMapping("/setpassword")
    public String setPasswordPage() {
        return "setpassword";
    }

    @PostMapping("/setpassword")
    public String savePassword(@RequestParam String username,
                               @RequestParam String password,
                               HttpSession session) {

        String email = (String) session.getAttribute("email");

        if (email == null) {
            return "redirect:/login";
        }

        Student user = repo.findByEmail(email);

        user.setUsername(username);
        user.setPassword(password);

        repo.save(user);

        session.setAttribute("user", user);

        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        Student user = (Student) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        return "dashboard";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session,
                         HttpServletRequest request,
                         HttpServletResponse response) {

        session.invalidate();

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookie.setValue(null);
                cookie.setPath("/");
                cookie.setMaxAge(0);
                response.addCookie(cookie);
            }
        }

        return "redirect:/login";
    }

    @GetMapping("/editProfile")
    public String editProfile(HttpSession session, Model model) {

        Student user = (Student) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);

        return "editProfile";
    }


    @PostMapping("/updateProfile")
    public String updateProfile(
            @RequestParam String fullname,
            @RequestParam String email,
            @RequestParam String mobile,
            @RequestParam String qualification,
            @RequestParam String city,
            HttpSession session) {

        Student user = (Student) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        user.setName(fullname);
        user.setEmail(email);
        user.setMobile(mobile);
        user.setQualification(qualification);
        user.setCity(city);

        repo.save(user);

        session.setAttribute("user", user);

        return "redirect:/dashboard";
    }
}