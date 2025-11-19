package fr._42.producer.controller;

import fr._42.producer.config.RabbitmqConfig;
import fr._42.producer.dto.StudentData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudentFormController {

    private final RabbitTemplate rabbitTemplate;

    public StudentFormController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping("/")
    public String showForm() {
        return "student-form";
    }

    @PostMapping("/submit")
    public String submitForm(StudentData studentData, RedirectAttributes redirectAttributes) {
        System.out.println("Received student data: " + studentData);

        rabbitTemplate.convertAndSend(RabbitmqConfig.SOCIAL_ASSISTANCE_EXCHANGE, "", studentData);
        redirectAttributes.addFlashAttribute("message",
            "✅ Application submitted successfully for " + studentData.getName() + "!");

        String routingKey = String.format(RabbitmqConfig.GRANT_ROUTING_KEY_PATTERN, studentData.getCourse());
        rabbitTemplate.convertAndSend(RabbitmqConfig.GRANT_EXCHANGE, routingKey, studentData);

        return "redirect:/";
    }
}

