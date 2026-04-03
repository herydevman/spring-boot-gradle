package chat.example.chta.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TemplateController {
    @GetMapping("/template")
    public String home(Model model) {
        model.addAttribute("name", "Herman");
        return "index"; // corresponds to src/main/resources/templates/index.html
    }
}
