package com.Swimetrics.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.Swimetrics.Service.SwimmerService;
import com.Swimetrics.model.Swimmer;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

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
    public String proccessform( @Valid @ModelAttribute("swimmer") Swimmer swimmer, Model model, 
                                BindingResult result)
    {
        if(result.hasErrors())
            return "form";
        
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

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable int id)
    {
        swimmerservice.delete(id);

        return "redirect:/Swimmers";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable("id") int id,Model model )
    {

        Swimmer swimmer=swimmerservice.find(id);

        model.addAttribute("swimmer", swimmer);
        model.addAttribute("specialization", specialization);
        model.addAttribute("type", type);

        return "form";
    }
    

    @GetMapping("/Search")
    public String SearchSwimmers(Model model, @RequestParam(value = "keyword", required = false) String keyword)
    {
        List<Swimmer> swimmers;

        if(keyword == null || keyword.isBlank())
        {
             swimmers=swimmerservice.findAll();
        }

        else
        {
           swimmers =swimmerservice.search(keyword);
        }

        model.addAttribute("swimmers", swimmers);
     model.addAttribute("keyword", keyword);


        return "Dashboard";
    }

}
