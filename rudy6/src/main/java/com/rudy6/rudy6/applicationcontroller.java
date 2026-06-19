package com.rudy6.rudy6;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class applicationcontroller {
    private final applicationrepository repository;
    public applicationcontroller(applicationrepository repository) {
        this.repository = repository;
        repository.createtableIfNotExists();
    }
    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("application", new form());
        return "index";

    
}


    @PostMapping("/submit")
    public String submitForm(form application) {
        repository.saveApplication(application);
        return "redirect:/analytics.html"; // revise to redirect to analytics page
    }
}
