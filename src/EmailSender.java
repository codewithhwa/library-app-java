/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nitro
 */
import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class EmailSender {
    
public static void sendPinToEmail(String email, String pin, String subject, String message){
        final String senderEmail = "24050974001@mhs.unesa.ac.id";
        final String senderPassword = "wgxlaacxocaiekvu";

        // SMTP Configuration
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com"); // Ganti sesuai provider
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });
        
        try{
         Message emailMessage = new MimeMessage(session);
            emailMessage.setFrom(new InternetAddress(senderEmail));
            emailMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
            emailMessage.setSubject(subject);
            emailMessage.setText(message);
            // Mengirim email
            Transport.send(emailMessage); // Ganti 'message' dengan 'emailMessage'
            System.out.println("Email berhasil dikirim ke " + email);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}

