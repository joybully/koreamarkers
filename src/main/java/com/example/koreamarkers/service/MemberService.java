package com.example.koreamarkers.service;

import com.example.koreamarkers.dto.LoginRequest;
import com.example.koreamarkers.dto.LoginResponse;
import com.example.koreamarkers.dto.SignupRequest;
import com.example.koreamarkers.entity.Member;
import com.example.koreamarkers.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public MemberService(MemberRepository memberRepository, BCryptPasswordEncoder passwordEncoder) {
        this.memberRepository = memberRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponse login(LoginRequest request) {
        Member member = memberRepository.findByEmail(request.getEmail())
                .orElse(null);

        if (member == null || !passwordEncoder.matches(request.getPassword(), member.getPassword())) {
            return new LoginResponse(false, "로그인에 실패했습니다.");
        }

        return new LoginResponse(true, "로그인에 성공했습니다.");
    }

    public LoginResponse signup(SignupRequest request) {
        if (memberRepository.existsByEmail(request.getEmail())) {
            return new LoginResponse(false, "이미 존재하는 이메일입니다.");
        }

        Member member = new Member();
        member.setEmail(request.getEmail());
        member.setPassword(passwordEncoder.encode(request.getPassword()));
        member.setMembershipGrade(request.getMembershipGrade());
        member.setName(request.getName());
        member.setAddress(request.getAddress());

        memberRepository.save(member);
        return new LoginResponse(true, "회원가입에 성공했습니다.");
    }
}
