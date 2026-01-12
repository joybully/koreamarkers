package com.example.koreamarkers.controller;

import com.example.koreamarkers.dto.DashboardStatsResponse;
import com.example.koreamarkers.dto.LoginRequest;
import com.example.koreamarkers.dto.LoginResponse;
import com.example.koreamarkers.dto.SignupRequest;
import com.example.koreamarkers.service.DashboardService;
import com.example.koreamarkers.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
public class AuthController {
    private final MemberService memberService;
    private final DashboardService dashboardService;

    @Autowired
    public AuthController(MemberService memberService, DashboardService dashboardService) {
        this.memberService = memberService;
        this.dashboardService = dashboardService;
    }

    @GetMapping("/")
    public String index() {
        return "forward:/index.html";
    }

    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        DashboardStatsResponse stats = dashboardService.getDashboardStats();
        model.addAttribute("stats", stats);
        return "dashboard";
    }

    @GetMapping("/api/dashboard/stats")
    public ResponseEntity<DashboardStatsResponse> getDashboardStats(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        DashboardStatsResponse stats;
        if (date != null) {
            stats = dashboardService.getStatsByDate(date);
        } else {
            stats = dashboardService.getDashboardStats();
        }
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/logout")
    public String logoutPage() {
        return "logout";
    }

    @GetMapping("/fail")
    public String failPage() {
        return "fail";
    }

    @PostMapping("/api/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = memberService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/api/signup")
    public ResponseEntity<LoginResponse> signup(@RequestBody SignupRequest request) {
        LoginResponse response = memberService.signup(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public String loginForm(@RequestParam String email, 
                           @RequestParam String password,
                           RedirectAttributes redirectAttributes) {
        LoginRequest request = new LoginRequest(email, password);
        LoginResponse response = memberService.login(request);
        
        if (response.isSuccess()) {
            return "redirect:/dashboard";
        } else {
            return "redirect:/fail";
        }
    }

    @PostMapping("/signup")
    public String signupForm(@RequestParam String email,
                            @RequestParam String password,
                            @RequestParam String membershipGrade,
                            @RequestParam String name,
                            @RequestParam String address,
                            RedirectAttributes redirectAttributes) {
        SignupRequest request = new SignupRequest(email, password, membershipGrade, name, address);
        LoginResponse response = memberService.signup(request);
        
        if (response.isSuccess()) {
            return "redirect:/";
        } else {
            redirectAttributes.addFlashAttribute("error", response.getMessage());
            return "redirect:/signup";
        }
    }
}
