package com.app.quizone_backend.helper;

import com.app.quizone_backend.dto.request.EmailRequest;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;

@Service
public class EmailService {
    @Value("${spring.mail.username}")
    private String fromEmail;

    @Autowired
    private JavaMailSender javaMailSender;

    @Autowired
    private TemplateEngine templateEngine;

    @Async("emailExecutor")
    public void sendEmail(EmailRequest emailRequest) {
        try {
            MimeMessage msg = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(msg, true, "UTF-8");
            helper.setFrom(fromEmail);
            helper.setTo(emailRequest.getToEmail());
            helper.setSubject(emailRequest.getSubject());
            helper.setText(emailRequest.getBody(), true);

//            if (pdfBytes != null && pdfBytes.length > 0){
//                helper.addAttachment(filename, new ByteArrayResource(pdfBytes));
//            }
//
//            if (attachment != null && attachment.exists()) {
//                helper.addAttachment(attachment.getName(), attachment);
//            }

            System.out.println(
                    "Email sent by thread: " + Thread.currentThread().getName()
            );

            javaMailSender.send(msg);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
