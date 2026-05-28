package com.example.mail.controller;

import com.example.mail.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller to trigger email sending for demonstration.
 */
@RestController
public class MailController {

    private final EmailService emailService;

    public MailController(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Endpoint to send a simple text email.
     * Example: GET http://localhost:8080/send-simple?to=recipient@example.com&subject=Test&body=Hello
     * @param to Recipient email address.
     * @param subject Email subject.
     * @param body Email body text.
     * @return Confirmation message.
     */
    @GetMapping("/send-simple")
    public ResponseEntity<String> sendSimple(@RequestParam String to,
                                             @RequestParam String subject,
                                             @RequestParam String body) {
        emailService.sendSimpleEmail(to, subject, body);
        return ResponseEntity.ok("Simple email sending initiated to " + to);
    }

    /**
     * Endpoint to send a simple text email asynchronously.
     * Example: GET http://localhost:8080/send-simple-async?to=recipient@example.com&subject=AsyncTest&body=HelloAsync
     * @param to Recipient email address.
     * @param subject Email subject.
     * @param body Email body text.
     * @return Confirmation message.
     */
    @GetMapping("/send-simple-async")
    public ResponseEntity<String> sendSimpleAsync(@RequestParam String to,
                                                  @RequestParam String subject,
                                                  @RequestParam String body) {
        emailService.sendSimpleEmailAsync(to, subject, body);
        return ResponseEntity.ok("Asynchronous simple email sending initiated to " + to + ". Check console for thread info.");
    }

    /**
     * Endpoint to send a complex HTML email with an optional attachment.
     * Example: GET http://localhost:8080/send-complex?to=recipient@example.com&subject=HTMLTest&body=<b>Hello</b><i>HTML</i>&attach=true
     * @param to Recipient email address.
     * @param subject Email subject.
     * @param body Email HTML content.
     * @param attach Whether to include an attachment (true/false).
     * @return Confirmation message.
     */
    @GetMapping("/send-complex")
    public ResponseEntity<String> sendComplex(@RequestParam String to,
                                              @RequestParam String subject,
                                              @RequestParam String body,
                                              @RequestParam(defaultValue = "false") boolean attach) {
        String htmlContent = "<html><body><h1>" + body + "</h1><p>This is an <b>HTML</b> email from Spring Boot!</p></body></html>";
        String attachmentPath = null;
        if (attach) {
            // Create a dummy file for attachment
            // Ensure this file exists in src/main/resources or a path accessible to the application
            // For demonstration, let's assume a file named 'dummy-attachment.txt' in resources
            // You might need to create this file manually for the demo to work.
            // Path will be relative to the project root or classpath.
            attachmentPath = "src/main/resources/dummy-attachment.txt";
            // Or for a file directly in resources:
            // attachmentPath = getClass().getClassLoader().getResource("dummy-attachment.txt").getFile();
        }
        emailService.sendComplexEmail(to, subject, htmlContent, attachmentPath);
        return ResponseEntity.ok("Complex email sending initiated to " + to + (attach ? " with attachment." : "."));
    }

    /**
     * Endpoint to send a complex HTML email with an optional attachment asynchronously.
     * Example: GET http://localhost:8080/send-complex-async?to=recipient@example.com&subject=AsyncHTMLTest&body=<b>Hello</b><i>AsyncHTML</i>&attach=true
     * @param to Recipient email address.
     * @param subject Email subject.
     * @param body Email HTML content.
     * @param attach Whether to include an attachment (true/false).
     * @return Confirmation message.
     */
    @GetMapping("/send-complex-async")
    public ResponseEntity<String> sendComplexAsync(@RequestParam String to,
                                                   @RequestParam String subject,
                                                   @RequestParam String body,
                                                   @RequestParam(defaultValue = "false") boolean attach) {
        String htmlContent = "<html><body><h1>" + body + "</h1><p>This is an <b>HTML</b> email from Spring Boot (Async)!</p></body></html>";
        String attachmentPath = null;
        if (attach) {
            attachmentPath = "src/main/resources/dummy-attachment.txt";
        }
        emailService.sendComplexEmailAsync(to, subject, htmlContent, attachmentPath);
        return ResponseEntity.ok("Asynchronous complex email sending initiated to " + to + (attach ? " with attachment." : ".") + " Check console for thread info.");
    }
}