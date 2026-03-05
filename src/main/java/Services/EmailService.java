package Services;

import javax.activation.DataHandler;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Properties;

/**
 * Envoi d'emails (facture en pièce jointe).
 * Configurez src/main/resources/mail.properties ou les propriétés système :
 * mail.smtp.host, mail.smtp.port, mail.smtp.auth, mail.user, mail.password
 */
public class EmailService {
    private static final String CONFIG = "mail.properties";

    public static boolean sendWithAttachment(String toEmail, String subject, String bodyText, File attachment) {
        if (toEmail == null || toEmail.trim().isEmpty()) return false;
        Properties props = loadMailProperties();
        String user = props.getProperty("mail.user");
        String password = props.getProperty("mail.password");
        if (user == null || password == null || user.isEmpty()) return false;
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(user, password);
            }
        });
        try {
            MimeMessage msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(user));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail.trim()));
            msg.setSubject(subject != null ? subject : "Facture");

            MimeMultipart multipart = new MimeMultipart();
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText(bodyText != null ? bodyText : "Veuillez trouver votre facture en pièce jointe.");
            multipart.addBodyPart(textPart);

            if (attachment != null && attachment.exists()) {
                MimeBodyPart attachPart = new MimeBodyPart();
                attachPart.setDataHandler(new DataHandler(new ByteArrayDataSource(Files.readAllBytes(attachment.toPath()), "application/pdf")));
                attachPart.setFileName(attachment.getName());
                multipart.addBodyPart(attachPart);
            }
            msg.setContent(multipart);
            Transport.send(msg);
            return true;
        } catch (MessagingException | IOException e) {
            return false;
        }
    }

    private static Properties loadMailProperties() {
        Properties props = new Properties();
        props.setProperty("mail.smtp.host", "smtp.gmail.com");
        props.setProperty("mail.smtp.port", "587");
        try {
            java.io.InputStream is = EmailService.class.getResourceAsStream("/" + CONFIG);
            if (is != null) {
                props.load(is);
                is.close();
            }
        } catch (IOException ignored) {}
        String host = System.getProperty("mail.smtp.host");
        if (host != null) props.setProperty("mail.smtp.host", host);
        String port = System.getProperty("mail.smtp.port");
        if (port != null) props.setProperty("mail.smtp.port", port);
        String user = System.getProperty("mail.user");
        if (user != null) props.setProperty("mail.user", user);
        String pwd = System.getProperty("mail.password");
        if (pwd != null) props.setProperty("mail.password", pwd);
        return props;
    }
}
