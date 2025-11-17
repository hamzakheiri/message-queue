package fr._42.producer.controller;

import fr._42.producer.dto.StudentData;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudentFormController {

    @GetMapping("/")
    public String showForm() {
        return "student-form";
    }

    @PostMapping("/submit")
    public String submitForm(StudentData studentData, RedirectAttributes redirectAttributes) {
        System.out.println("Received student data: " + studentData);
        
        // TODO: Send to RabbitMQ exchanges
        
        redirectAttributes.addFlashAttribute("message", 
            "✅ Application submitted successfully for " + studentData.getName() + "!");
        
        return "redirect:/";
    }
}

