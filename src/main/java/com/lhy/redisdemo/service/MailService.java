package com.lhy.redisdemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendSimpleMail() {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("1932365387@qq.com");           // 发件人（必须与配置一致）
        message.setTo("18889101697@139.com");           // 收件人
        message.setCc("wahahacc-user@example.com");           // 抄送（可选）
        message.setSubject("这是一封测试邮件");          // 主题
        message.setText("Hello，这是邮件正文！");       // 正文

        mailSender.send(message);
        System.out.println("📧 邮件已发送！");
    }
}