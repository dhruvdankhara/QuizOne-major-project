package com.app.quizone_backend.service.serviceImpl;

import com.app.quizone_backend.dto.request.EmailRequest;
import com.app.quizone_backend.entity.Otp;
import com.app.quizone_backend.entity.Users;
import com.app.quizone_backend.helper.EmailService;
import com.app.quizone_backend.repository.OtpRepository;
import com.app.quizone_backend.service.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OtpServiceImpl implements OtpService {

    @Value("${otp.verification}")
    private String otpVerificationSubject;

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private TemplateEngine templateEngine;

    @Autowired
    private EmailService emailService;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void generateOtp(Users user) {
        int code = new Random().nextInt(999999 - 111111 + 1) + 111111;

        String otp = String.valueOf(code);

        Context context = new Context();
        context.setVariable("otp", otp);
        context.setVariable("userName", user.getUserName());
        context.setVariable("expiryMinutes", 10);
        context.setVariable("year", LocalDateTime.now().getYear());

        String emailBody = templateEngine.process("otp-email", context);

        EmailRequest emailRequest = new EmailRequest();
        emailRequest.setSubject(otpVerificationSubject);
        emailRequest.setBody(emailBody);
        emailRequest.setToEmail(user.getEmail());

        storeOtp(user.getEmail(), otp);

        emailService.sendEmail(emailRequest);
    }

    private void storeOtp(String email, String otp) {
        Otp dbOtp = otpRepository.findByEmail(email);

        if (dbOtp == null) {
            dbOtp = new Otp();
            dbOtp.setEmail(email);
        }
        dbOtp.setOtp(otp);
        dbOtp.setCreatedAt(LocalDateTime.now());
        dbOtp.setExpiredAt(LocalDateTime.now().plusMinutes(10));
        otpRepository.save(dbOtp);
    }
}
