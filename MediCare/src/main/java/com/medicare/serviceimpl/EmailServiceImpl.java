package com.medicare.serviceimpl;

import com.medicare.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailServiceImpl.class);

    private final JavaMailSender mailSender;

    @Autowired
    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void enviarCorreoBienvenida(String destinatario, String nombreUsuario) {
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setTo(destinatario);
            mensaje.setSubject("Bienvenido(a) a MediCare");
            mensaje.setText("Hola " + nombreUsuario + ",\n\n"
                    + "Tu cuenta en la plataforma MediCare ha sido creada exitosamente.\n"
                    + "Ya puedes ingresar al sistema con tu correo y contrasena.\n\n"
                    + "Saludos,\n"
                    + "Equipo MediCare");
            mailSender.send(mensaje);
            log.info("Correo de bienvenida enviado a {}", destinatario);
        } catch (Exception e) {
            // No se interrumpe el registro del usuario si el envio de correo falla
            log.error("No se pudo enviar el correo de bienvenida a {}: {}", destinatario, e.getMessage());
        }
    }
}
