package com.Swimetrics.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.Swimetrics.Service.SwimmerService;
import com.Swimetrics.model.Swimmer;

import jakarta.validation.Valid;

@Controller
public class SwimmerController {
    
    private SwimmerService swimmerservice;

    public SwimmerController ( SwimmerService swimmerservice)
    {
        this.swimmerservice=swimmerservice;
    }

    @Value("${specialization}")
    List<String> specialization;

    @Value("${type}")
    List<String> type;

    @GetMapping("/form")
    public String showform(Model model)
    {
        Swimmer swimmer = new Swimmer();
        model.addAttribute("swimmer", swimmer);
        model.addAttribute("specialization", specialization);
        model.addAttribute("type", type);

        return "form";
    }
    
    @PostMapping("/process")
    public String proccessform( @ModelAttribute("swimmer") Swimmer swimmer, Model model)
    {
        swimmerservice.add(swimmer);

        return "form";
    }

    @GetMapping("/Swimmers")
    public String allSwimmers(Model model)
    {
        List<Swimmer> swimmers=swimmerservice.findAll();

        model.addAttribute("swimmers", swimmers);

        return "Dashboard";
    }
    @GetMapping("/profile/{id}")
    public String profile(Model model, @PathVariable int id)
    {
        Swimmer swimmer=swimmerservice.find(id);

        model.addAttribute("swimmer", swimmer);

        return "profile";
    }
    
}
