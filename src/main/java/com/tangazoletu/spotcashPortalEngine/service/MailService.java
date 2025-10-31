package com.tangazoletu.spotcashPortalEngine.service;


import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.env.Environment;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.internet.MimeMessage;
import java.util.concurrent.ForkJoinPool;

@Slf4j
@AllArgsConstructor
@Service
public class MailService {

    private final JavaMailSender mailSender;
    private final SharedFunctions sharedFunctions;

    private final Environment environment;
    public void sendMail(String to, String subject, String text) throws Exception {
        log.info("Sending email to: [{}], subject: [{}], text: [{}] ", to, subject, text);
        String emailFrom = sharedFunctions.getGlobalParamValue("EMAIL_FROM");
        if(emailFrom.isEmpty()) emailFrom = "info@tangazoletu.com";
        String fromName = sharedFunctions.getGlobalParamValue("EMAIL_FROM_NAME");
        if(fromName.isEmpty()) emailFrom = "TANGAZOLETU";

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setFrom(emailFrom, fromName);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(text, true); // true indicates the text is HTML

        ForkJoinPool.commonPool().execute(() -> {
            try {
                mailSender.send(message);
                log.info("Mail sent successfully ...");
            } catch (Exception e) {
                log.error("Error sending email : {}", e.getMessage());
                e.printStackTrace();
            }
        });
    }



}


